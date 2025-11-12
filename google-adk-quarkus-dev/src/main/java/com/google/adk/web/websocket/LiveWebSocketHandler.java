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
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ServerEndpoint("/run_live")
@ApplicationScoped
public class LiveWebSocketHandler {
  private static final Logger log = LoggerFactory.getLogger(LiveWebSocketHandler.class);
  private final ConcurrentHashMap<String, LiveRequestQueue> liveRequestQueues =
      new ConcurrentHashMap<>();
  private final ConcurrentHashMap<String, Disposable> liveSubscriptions = new ConcurrentHashMap<>();

  @Inject ObjectMapper objectMapper;
  @Inject BaseSessionService sessionService;
  @Inject RunnerService runnerService;

  @OnOpen
  public void onOpen(Session session) {
    var queryParams = session.getRequestParameterMap();
    String appName = queryParams.get("app_name").get(0);
    String userId = queryParams.get("user_id").get(0);
    String sessionId = queryParams.get("session_id").get(0);
    log.info(
        "WebSocket connection established: {} for app: {}, user: {}, session: {}",
        session.getId(),
        appName,
        userId,
        sessionId);

    try {
      var adkSession =
          sessionService.getSession(appName, userId, sessionId, Optional.empty()).blockingGet();
      if (adkSession == null) {
        log.warn(
            "Session not found for WebSocket: app={}, user={}, id={}. Closing connection.",
            appName,
            userId,
            sessionId);
        session.close(new CloseReason(CloseReason.CloseCodes.VIOLATED_POLICY, "Session not found"));
        return;
      }
      LiveRequestQueue liveRequestQueue = new LiveRequestQueue();
      liveRequestQueues.put(session.getId(), liveRequestQueue);

      Runner runner = this.runnerService.getRunner(appName);
      RunConfig runConfig =
          RunConfig.builder()
              .setResponseModalities(ImmutableList.of(new Modality(Modality.Known.AUDIO)))
              .setStreamingMode(StreamingMode.BIDI)
              .build();

      var eventStream = runner.runLive(adkSession, liveRequestQueue, runConfig);

      Disposable disposable =
          eventStream
              .subscribeOn(Schedulers.io())
              .observeOn(Schedulers.io())
              .subscribe(
                  event -> {
                    try {
                      String jsonEvent = objectMapper.writeValueAsString(event);
                      log.debug(
                          "Sending event via WebSocket session {}: {}", session.getId(), jsonEvent);
                      session.getAsyncRemote().sendText(jsonEvent);
                    } catch (Exception e) {
                      log.error(
                          "Error sending event via WebSocket session {}", session.getId(), e);
                    }
                  },
                  error -> {
                    log.error(
                        "Error in run_live stream for WebSocket session {}: {}",
                        session.getId(),
                        error.getMessage(),
                        error);
                    try {
                      session.close(
                          new CloseReason(
                              CloseReason.CloseCodes.UNEXPECTED_CONDITION, error.getMessage()));
                    } catch (IOException e) {
                      log.error("Error closing session after error", e);
                    }
                  },
                  () -> {
                    log.debug("run_live stream completed for WebSocket session {}", session.getId());
                    try {
                      session.close();
                    } catch (IOException e) {
                      log.error("Error closing session after completion", e);
                    }
                  });
      liveSubscriptions.put(session.getId(), disposable);
    } catch (Exception e) {
      log.error("Error opening websocket connection", e);
      try {
        session.close(
            new CloseReason(CloseReason.CloseCodes.UNEXPECTED_CONDITION, e.getMessage()));
      } catch (IOException ex) {
        log.error("Error closing session after error", ex);
      }
    }
  }

  @OnMessage
  public void onMessage(String message, Session session) {
    LiveRequestQueue liveRequestQueue = liveRequestQueues.get(session.getId());
    if (liveRequestQueue == null) {
      log.warn(
          "Received message on WebSocket session {} but LiveRequestQueue is not available (null)."
              + " Message: {}",
          session.getId(),
          message);
      return;
    }

    try {
      log.debug("Received text message on WebSocket session {}: {}", session.getId(), message);
      JsonNode rootNode = objectMapper.readTree(message);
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
          session.getId(),
          message,
          e);
      session
          .getAsyncRemote()
          .sendText(
              "{\"error\":\"Invalid JSON format for LiveRequest\", \"details\":\""
                  + e.getMessage()
                  + "\"}");
    } catch (Exception e) {
      log.error(
          "Unexpected error processing text message for WebSocket session {}: {}",
          session.getId(),
          message,
          e);
    }
  }

  @OnClose
  public void onClose(Session session, CloseReason closeReason) {
    log.info(
        "WebSocket session {} closed because of {}", session.getId(), closeReason.getReason());
    cleanupSession(session);
  }

  @OnError
  public void onError(Session session, Throwable throwable) {
    log.error("WebSocket session {} error", session.getId(), throwable);
    cleanupSession(session);
  }

  private void cleanupSession(Session session) {
    LiveRequestQueue liveRequestQueue = liveRequestQueues.remove(session.getId());
    if (liveRequestQueue != null) {
      liveRequestQueue.close(); // Signal end of input to the runner
      log.debug("Called close() on LiveRequestQueue for session {}", session.getId());
    }

    Disposable disposable = liveSubscriptions.remove(session.getId());
    if (disposable != null && !disposable.isDisposed()) {
      disposable.dispose();
    }
    log.debug("Cleaned up resources for WebSocket session {}", session.getId());
  }
}
