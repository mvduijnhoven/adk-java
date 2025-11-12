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

import com.google.adk.agents.RunConfig;
import com.google.adk.agents.RunConfig.StreamingMode;
import com.google.adk.events.Event;
import com.google.adk.runner.Runner;
import com.google.adk.web.dto.AgentRunRequest;
import com.google.adk.web.service.RunnerService;
import com.google.common.collect.Lists;
import io.reactivex.rxjava3.core.Flowable;
import io.smallrye.mutiny.Multi;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Controller handling agent execution endpoints. */
@Path("/api")
@ApplicationScoped
public class ExecutionController {

  private static final Logger log = LoggerFactory.getLogger(ExecutionController.class);

  private final RunnerService runnerService;

  @Inject
  public ExecutionController(RunnerService runnerService) {
    this.runnerService = runnerService;
  }

  /**
   * Executes a non-streaming agent run for a given session and message.
   *
   * @param request The AgentRunRequest containing run details.
   * @return A list of events generated during the run.
   * @throws BadRequestException if the appName or sessionId is missing.
   * @throws InternalServerErrorException if the run fails.
   */
  @POST
  @Path("/run")
  @Produces(MediaType.APPLICATION_JSON)
  public List<Event> agentRun(AgentRunRequest request) {
    if (request.appName == null || request.appName.trim().isEmpty()) {
      log.warn("appName cannot be null or empty in POST /run request.");
      throw new BadRequestException("appName cannot be null or empty");
    }
    if (request.sessionId == null || request.sessionId.trim().isEmpty()) {
      log.warn("sessionId cannot be null or empty in POST /run request.");
      throw new BadRequestException("sessionId cannot be null or empty");
    }
    log.info("Request received for POST /run for session: {}", request.sessionId);

    Runner runner = this.runnerService.getRunner(request.appName);
    try {
      RunConfig runConfig = RunConfig.builder().setStreamingMode(StreamingMode.NONE).build();
      Flowable<Event> eventStream =
          runner.runAsync(request.userId, request.sessionId, request.newMessage, runConfig);
      List<Event> events = Lists.newArrayList(eventStream.blockingIterable());
      log.info("Agent run for session {} generated {} events.", request.sessionId, events.size());
      return events;
    } catch (Exception e) {
      log.error("Error during agent run for session {}", request.sessionId, e);
      throw new InternalServerErrorException("Agent run failed", e);
    }
  }

  /**
   * Executes an agent run and streams the resulting events using Server-Sent Events (SSE).
   *
   * @param request The AgentRunRequest containing run details.
   * @return A Multi that will stream events to the client.
   */
  @POST
  @Path("/run_sse")
  @Produces(MediaType.SERVER_SENT_EVENTS)
  public Multi<String> agentRunSse(AgentRunRequest request) {
    if (request.appName == null || request.appName.trim().isEmpty()) {
      log.warn("appName cannot be null or empty in POST /run_sse request.");
      throw new BadRequestException("appName cannot be null or empty");
    }
    if (request.sessionId == null || request.sessionId.trim().isEmpty()) {
      log.warn("sessionId cannot be null or empty in POST /run_sse request.");
      throw new BadRequestException("sessionId cannot be null or empty");
    }
    log.info("Request received for POST /run_sse for session: {}", request.sessionId);

    Runner runner = this.runnerService.getRunner(request.appName);
    RunConfig runConfig =
        RunConfig.builder()
            .setStreamingMode(request.getStreaming() ? StreamingMode.SSE : StreamingMode.NONE)
            .build();
    Flowable<Event> eventStream =
        runner.runAsync(request.userId, request.sessionId, request.newMessage, runConfig);

    return Multi.createFrom()
        .publisher(eventStream)
        .onItem()
        .transform(Event::toJson)
        .onFailure()
        .invoke(
            e -> log.error("Error during agent run for session {}", request.sessionId, e));
  }
}
