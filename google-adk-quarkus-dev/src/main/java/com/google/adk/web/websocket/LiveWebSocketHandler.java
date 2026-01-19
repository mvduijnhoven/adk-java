/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.google.adk.web.websocket;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.adk.agents.LiveRequest;
import com.google.adk.agents.LiveRequestQueue;
import com.google.adk.agents.RunConfig;
import com.google.adk.agents.RunConfig.StreamingMode;
import com.google.adk.events.Event;
import com.google.adk.runner.Runner;
import com.google.adk.sessions.BaseSessionService;
import com.google.adk.web.service.RunnerService;
import com.google.common.collect.ImmutableList;
import com.google.genai.types.Blob;
import com.google.genai.types.Content;
import com.google.genai.types.Modality;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.net.URI;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * WebSocket Handler for the /run_live endpoint.
 *
 * <p>Manages bidirectional communication for live agent interactions. Assumes the
 * com.google.adk.runner.Runner class has a method: {@code public Flowable<Event> runLive(Session
 * session, Flowable<LiveRequest> liveRequests, List<String> modalities)}
 */
@ServerEndpoint("/run_live")
@ApplicationScoped
public class LiveWebSocketHandler {
  private static final Logger log = LoggerFactory.getLogger(LiveWebSocketHandler.class);

  // WebSocket constants
  private static final String LIVE_REQUEST_QUEUE_ATTR = "liveRequestQueue";
  private static final String LIVE_SUBSCRIPTION_ATTR = "liveSubscription";
  private static final int WEBSOCKET_MAX_BYTES_FOR_REASON = 123;
  private static final int WEBSOCKET_PROTOCOL_ERROR = 1002;
  private static final int WEBSOCKET_INTERNAL_SERVER_ERROR = 1011;

  private final ObjectMapper objectMapper;
  private final BaseSessionService sessionService;
  private final RunnerService runnerService;

  @Inject
  public LiveWebSocketHandler(
      ObjectMapper objectMapper, BaseSessionService sessionService, RunnerService runnerService) {
    this.objectMapper = objectMapper;
    this.sessionService = sessionService;
    this.runnerService = runnerService;
  }

  @OnOpen
  public void onOpen(Session wsSession) throws Exception {
    URI uri = wsSession.getRequestURI();
    if (uri == null) {
      log.warn("WebSocket session URI is null, cannot establish connection.");
      wsSession.close(new CloseReason(CloseReason.CloseCodes.UNEXPECTED_CONDITION, "Invalid URI"));
      return;
    }
    String path = uri.getPath();
    log.info("WebSocket connection established: {} from {}", wsSession.getId(), uri);

    String query = uri.getQuery();
    String appName = extractQueryParam(query, "app_name");
    String userId = extractQueryParam(query, "user_id");
    String sessionId = extractQueryParam(query, "session_id");

    if (appName == null || appName.trim().isEmpty()) {
      log.warn(
          "WebSocket connection for session {} rejected: app_name query parameter is required and"
              + " cannot be empty. URI: {}",
          wsSession.getId(),
          uri);
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.VIOLATED_POLICY,
              "app_name query parameter is required and cannot be empty"));
      return;
    }
    if (sessionId == null || sessionId.trim().isEmpty()) {
      log.warn(
          "WebSocket connection for session {} rejected: session_id query parameter is required"
              + " and cannot be empty. URI: {}",
          wsSession.getId(),
          uri);
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.VIOLATED_POLICY,
              "session_id query parameter is required and cannot be empty"));
      return;
    }

    log.debug(
        "Extracted params for WebSocket session {}: appName={}, userId={}, sessionId={},",
        wsSession.getId(),
        appName,
        userId,
        sessionId);

    RunConfig runConfig =
        RunConfig.builder()
            .setResponseModalities(ImmutableList.of(new Modality(Modality.Known.AUDIO)))
            .setStreamingMode(StreamingMode.BIDI)
            .build();

    com.google.adk.sessions.Session session;
    try {
      session =
          sessionService.getSession(appName, userId, sessionId, Optional.empty()).blockingGet();
      if (session == null) {
        log.warn(
            "Session not found for WebSocket: app={}, user={}, id={}. Closing connection.",
            appName,
            userId,
            sessionId);
        wsSession.close(
            new CloseReason(CloseReason.CloseCodes.PROTOCOL_ERROR, "Session not found"));
        return;
      }
    } catch (Exception e) {
      log.error(
          "Error retrieving session for WebSocket: app={}, user={}, id={}",
          appName,
          userId,
          sessionId,
          e);
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.UNEXPECTED_CONDITION, "Failed to retrieve session"));
      return;
    }

    LiveRequestQueue liveRequestQueue = new LiveRequestQueue();
    wsSession.getUserProperties().put(LIVE_REQUEST_QUEUE_ATTR, liveRequestQueue);

    Runner runner;
    try {
      runner = this.runnerService.getRunner(appName);
    } catch (IllegalStateException e) {
      log.error(
          "Failed to get runner for app {} during WebSocket connection: {}",
          appName,
          e.getMessage());
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.UNEXPECTED_CONDITION,
              "Runner unavailable: " + e.getMessage()));
      return;
    }

    Flowable<Event> eventStream = runner.runLive(session, liveRequestQueue, runConfig);

    Disposable disposable =
        eventStream
            .subscribeOn(Schedulers.io()) // Offload runner work
            .observeOn(Schedulers.io()) // Send messages on I/O threads
            .subscribe(
                event -> {
                  try {
                    String jsonEvent = objectMapper.writeValueAsString(event);
                    log.debug(
                        "Sending event via WebSocket session {}: {}", wsSession.getId(), jsonEvent);
                    wsSession.getBasicRemote().sendText(jsonEvent);
                  } catch (JsonProcessingException e) {
                    log.error(
                        "Error serializing event to JSON for WebSocket session {}",
                        wsSession.getId(),
                        e);
                    // Decide if to close session or just log
                  } catch (IOException e) {
                    log.error(
                        "IOException sending message via WebSocket session {}",
                        wsSession.getId(),
                        e);
                    // This might mean the session is already closed or problematic
                    // Consider closing/disposing here
                    try {
                      wsSession.close(
                          new CloseReason(
                              CloseReason.CloseCodes.UNEXPECTED_CONDITION,
                              "Error sending message"));
                    } catch (IOException closeException) {
                      log.warn(
                          "Failed to close WebSocket connection after send error: {}",
                          closeException.getMessage());
                    }
                  }
                },
                error -> {
                  log.error(
                      "Error in run_live stream for WebSocket session {}: {}",
                      wsSession.getId(),
                      error.getMessage(),
                      error);
                  String reason = error.getMessage() != null ? error.getMessage() : "Unknown error";
                  try {
                    wsSession.close(
                        new CloseReason(
                            CloseReason.CloseCodes.UNEXPECTED_CONDITION,
                            reason.substring(
                                0, Math.min(reason.length(), WEBSOCKET_MAX_BYTES_FOR_REASON))));
                  } catch (IOException closeException) {
                    log.warn(
                        "Failed to close WebSocket connection after stream error: {}",
                        closeException.getMessage());
                  }
                },
                () -> {
                  log.debug(
                      "run_live stream completed for WebSocket session {}", wsSession.getId());
                  try {
                    wsSession.close(
                        new CloseReason(CloseReason.CloseCodes.NORMAL_CLOSURE, "Normal"));
                  } catch (IOException closeException) {
                    log.warn(
                        "Failed to close WebSocket connection normally: {}",
                        closeException.getMessage());
                  }
                });
    wsSession.getUserProperties().put(LIVE_SUBSCRIPTION_ATTR, disposable);
    log.debug("Live run started for WebSocket session {}", wsSession.getId());
  }

  @OnMessage
  public void onMessage(Session wsSession, String message) throws Exception {
    LiveRequestQueue liveRequestQueue =
        (LiveRequestQueue) wsSession.getUserProperties().get(LIVE_REQUEST_QUEUE_ATTR);

    if (liveRequestQueue == null) {
      log.warn(
          "Received message on WebSocket session {} but LiveRequestQueue is not available (null)."
              + " Message: {}",
          wsSession.getId(),
          message);
      return;
    }

    try {
      String payload = message;
      log.debug("Received text message on WebSocket session {}: {}", wsSession.getId(), payload);

      JsonNode rootNode = objectMapper.readTree(payload);
      LiveRequest.Builder liveRequestBuilder = LiveRequest.builder();

      if (rootNode.has("content")) {
        Content content = objectMapper.treeToValue(rootNode.get("content"), Content.class);
        liveRequestBuilder.content(content);
      }

      if (rootNode.has("blob")) {
        JsonNode blobNode = rootNode.get("blob");
        Blob.Builder blobBuilder = Blob.builder();
        if (blobNode.has("displayName")) {
          blobBuilder.displayName(blobNode.get("displayName").asText());
        }
        if (blobNode.has("data")) {
          blobBuilder.data(blobNode.get("data").binaryValue());
        }
        // Handle both mime_type and mimeType. Blob states mimeType but we get mime_type from the
        // frontend.
        String mimeType =
            blobNode.has("mimeType")
                ? blobNode.get("mimeType").asText()
                : (blobNode.has("mime_type") ? blobNode.get("mime_type").asText() : null);
        if (mimeType != null) {
          blobBuilder.mimeType(mimeType);
        }
        liveRequestBuilder.blob(blobBuilder.build());
      }
      LiveRequest liveRequest = liveRequestBuilder.build();
      liveRequestQueue.send(liveRequest);
    } catch (JsonProcessingException e) {
      log.error(
          "Error deserializing LiveRequest from WebSocket message for session {}: {}",
          wsSession.getId(),
          message,
          e);
      wsSession
          .getBasicRemote()
          .sendText(
              "{\"error\":\"Invalid JSON format for LiveRequest\", \"details\":\""
                  + e.getMessage()
                  + "\"}");
    } catch (Exception e) {
      log.error(
          "Unexpected error processing text message for WebSocket session {}: {}",
          wsSession.getId(),
          message,
          e);
      String reason = e.getMessage() != null ? e.getMessage() : "Error processing message";
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.UNEXPECTED_CONDITION,
              reason.substring(0, Math.min(reason.length(), WEBSOCKET_MAX_BYTES_FOR_REASON))));
    }
  }

  @OnError
  public void onError(Session wsSession, Throwable exception) throws Exception {
    log.error(
        "WebSocket transport error for session {}: {}",
        wsSession.getId(),
        exception.getMessage(),
        exception);
    // Cleanup resources similar to afterConnectionClosed
    cleanupSession(wsSession);
    if (wsSession.isOpen()) {
      String reason = exception.getMessage() != null ? exception.getMessage() : "Transport error";
      wsSession.close(
          new CloseReason(
              CloseReason.CloseCodes.PROTOCOL_ERROR,
              reason.substring(0, Math.min(reason.length(), WEBSOCKET_MAX_BYTES_FOR_REASON))));
    }
  }

  @OnClose
  public void onClose(Session wsSession, CloseReason status) throws Exception {
    log.info(
        "WebSocket connection closed: {} with status {}", wsSession.getId(), status.toString());
    cleanupSession(wsSession);
  }

  private void cleanupSession(Session wsSession) {
    LiveRequestQueue liveRequestQueue =
        (LiveRequestQueue) wsSession.getUserProperties().remove(LIVE_REQUEST_QUEUE_ATTR);
    if (liveRequestQueue != null) {
      liveRequestQueue.close(); // Signal end of input to the runner
      log.debug("Called close() on LiveRequestQueue for session {}", wsSession.getId());
    }

    Disposable disposable =
        (Disposable) wsSession.getUserProperties().remove(LIVE_SUBSCRIPTION_ATTR);
    if (disposable != null && !disposable.isDisposed()) {
      disposable.dispose();
    }
    log.debug("Cleaned up resources for WebSocket session {}", wsSession.getId());
  }

  private String extractQueryParam(String query, String key) {
    if (query == null || query.isEmpty()) {
      return null;
    }
    String[] pairs = query.split("&");
    for (String pair : pairs) {
      String[] parts = pair.split("=", 2);
      if (parts.length == 2 && key.equals(parts[0])) {
        return parts[1];
      }
    }
    return null;
  }
}
