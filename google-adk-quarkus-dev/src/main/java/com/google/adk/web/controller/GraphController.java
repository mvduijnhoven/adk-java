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

package com.google.adk.web.controller;

import com.google.adk.agents.BaseAgent;
import com.google.adk.events.Event;
import com.google.adk.sessions.BaseSessionService;
import com.google.adk.sessions.Session;
import com.google.adk.web.AgentGraphGenerator;
import com.google.adk.web.AgentLoader;
import com.google.adk.web.dto.GraphResponse;
import com.google.common.collect.ImmutableList;
import com.google.genai.types.FunctionCall;
import com.google.genai.types.FunctionResponse;
import io.reactivex.rxjava3.core.Maybe;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Controller handling graph generation endpoints. */
@Path("/api")
@ApplicationScoped
public class GraphController {

  private static final Logger log = LoggerFactory.getLogger(GraphController.class);

  private final BaseSessionService sessionService;
  private final AgentLoader agentProvider;

  @Inject
  public GraphController(BaseSessionService sessionService, AgentLoader agentProvider) {
    this.sessionService = sessionService;
    this.agentProvider = agentProvider;
  }

  /**
   * Finds a session by its identifiers or throws a NotFoundException if not found or if there's an
   * app/user mismatch.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @return The found Session object.
   * @throws NotFoundException if the session doesn't exist or belongs to a different app/user.
   */
  private Session findSessionOrThrow(String appName, String userId, String sessionId) {
    Maybe<Session> maybeSession =
        sessionService.getSession(appName, userId, sessionId, Optional.empty());

    Session session = maybeSession.blockingGet();

    if (session == null) {
      log.warn(
          "Session not found for appName={}, userId={}, sessionId={}", appName, userId, sessionId);
      throw new NotFoundException(
          String.format(
              "Session not found: appName=%s, userId=%s, sessionId=%s",
              appName, userId, sessionId));
    }

    if (!Objects.equals(session.appName(), appName) || !Objects.equals(session.userId(), userId)) {
      log.warn(
          "Session ID {} found but appName/userId mismatch (Expected: {}/{}, Found: {}/{}) -"
              + " Treating as not found.",
          sessionId,
          appName,
          userId,
          session.appName(),
          session.userId());

      throw new NotFoundException("Session found but belongs to a different app/user.");
    }
    log.debug("Found session: {}", sessionId);
    return session;
  }

  /**
   * Endpoint to get a graph representation of an event (currently returns a placeholder). Requires
   * Graphviz or similar tooling for full implementation.
   *
   * @param appName Application name.
   * @param userId User ID.
   * @param sessionId Session ID.
   * @param eventId Event ID.
   * @return Response containing a GraphResponse with placeholder DOT source.
   * @throws NotFoundException if the session or event is not found.
   */
  @GET
  @Path("/apps/{appName}/users/{userId}/sessions/{sessionId}/events/{eventId}/graph")
  @Produces(MediaType.APPLICATION_JSON)
  public Response getEventGraph(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId,
      @PathParam("eventId") String eventId) {
    log.info(
        "Request received for GET /apps/{}/users/{}/sessions/{}/events/{}/graph",
        appName,
        userId,
        sessionId,
        eventId);

    BaseAgent currentAppAgent;
    try {
      currentAppAgent = agentProvider.loadAgent(appName);
    } catch (java.util.NoSuchElementException e) {
      log.warn("Agent app '{}' not found for graph generation.", appName);
      return Response.status(Response.Status.NOT_FOUND)
          .entity(new GraphResponse("Agent app not found: " + appName))
          .build();
    } catch (IllegalStateException e) {
      log.warn("Agent app '{}' failed to load for graph generation: {}", appName, e.getMessage());
      return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
          .entity(new GraphResponse("Agent app failed to load: " + appName))
          .build();
    }

    Session session = findSessionOrThrow(appName, userId, sessionId);
    Event event =
        session.events().stream()
            .filter(e -> Objects.equals(e.id(), eventId))
            .findFirst()
            .orElse(null);

    if (event == null) {
      log.warn("Event {} not found in session {}", eventId, sessionId);
      return Response.ok(new GraphResponse(null)).build();
    }

    log.debug("Found event {} for graph generation.", eventId);

    List<List<String>> highlightPairs = new ArrayList<>();
    String eventAuthor = event.author();
    List<FunctionCall> functionCalls = event.functionCalls();
    List<FunctionResponse> functionResponses = event.functionResponses();

    if (!functionCalls.isEmpty()) {
      log.debug("Processing {} function calls for highlighting.", functionCalls.size());
      for (FunctionCall fc : functionCalls) {
        Optional<String> toolName = fc.name();
        if (toolName.isPresent() && !toolName.get().isEmpty()) {
          highlightPairs.add(ImmutableList.of(eventAuthor, toolName.get()));
          log.trace("Adding function call highlight: {} -> {}", eventAuthor, toolName.get());
        }
      }
    } else if (!functionResponses.isEmpty()) {
      log.debug("Processing {} function responses for highlighting.", functionResponses.size());
      for (FunctionResponse fr : functionResponses) {
        Optional<String> toolName = fr.name();
        if (toolName.isPresent() && !toolName.get().isEmpty()) {
          highlightPairs.add(ImmutableList.of(toolName.get(), eventAuthor));
          log.trace("Adding function response highlight: {} -> {}", toolName.get(), eventAuthor);
        }
      }
    } else {
      log.debug("Processing simple event, highlighting author: {}", eventAuthor);
      highlightPairs.add(ImmutableList.of(eventAuthor, eventAuthor));
    }

    Optional<String> dotSourceOpt =
        AgentGraphGenerator.getAgentGraphDotSource(currentAppAgent, highlightPairs);

    if (dotSourceOpt.isPresent()) {
      log.debug("Successfully generated graph DOT source for event {}", eventId);
      return Response.ok(new GraphResponse(dotSourceOpt.get())).build();
    } else {
      log.warn(
          "Failed to generate graph DOT source for event {} with agent {}",
          eventId,
          currentAppAgent.name());
      return Response.ok(new GraphResponse("Could not generate graph for this event.")).build();
    }
  }
}
