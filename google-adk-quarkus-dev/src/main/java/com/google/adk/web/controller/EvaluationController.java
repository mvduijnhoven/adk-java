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

import com.google.adk.web.dto.AddSessionToEvalSetRequest;
import com.google.adk.web.dto.RunEvalRequest;
import com.google.adk.web.dto.RunEvalResult;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Controller handling evaluation-related endpoints (mostly placeholder implementations). */
@Path("/api")
@ApplicationScoped
public class EvaluationController {

  private static final Logger log = LoggerFactory.getLogger(EvaluationController.class);

  /** Placeholder for creating an evaluation set. */
  @POST
  @Path("/apps/{appName}/eval_sets/{evalSetId}")
  public Response createEvalSet(
      @PathParam("appName") String appName, @PathParam("evalSetId") String evalSetId) {
    log.warn("Endpoint /apps/{}/eval_sets/{} (POST) is not implemented", appName, evalSetId);
    return Response.status(Response.Status.NOT_IMPLEMENTED)
        .entity(Collections.singletonMap("message", "Eval set creation not implemented"))
        .build();
  }

  /** Placeholder for listing evaluation sets. */
  @GET
  @Path("/apps/{appName}/eval_sets")
  @Produces(MediaType.APPLICATION_JSON)
  public List<String> listEvalSets(@PathParam("appName") String appName) {
    log.warn("Endpoint /apps/{}/eval_sets (GET) is not implemented", appName);
    return Collections.emptyList();
  }

  /** Placeholder for adding a session to an evaluation set. */
  @POST
  @Path("/apps/{appName}/eval_sets/{evalSetId}/add-session")
  public Response addSessionToEvalSet(
      @PathParam("appName") String appName,
      @PathParam("evalSetId") String evalSetId,
      AddSessionToEvalSetRequest req) {
    log.warn(
        "Endpoint /apps/{}/eval_sets/{}/add-session is not implemented. Request details:"
            + " evalId={}, sessionId={}, userId={}",
        appName,
        evalSetId,
        req.getEvalId(),
        req.getSessionId(),
        req.getUserId());
    return Response.status(Response.Status.NOT_IMPLEMENTED)
        .entity(
            Collections.singletonMap("message", "Adding session to eval set not implemented"))
        .build();
  }

  /** Placeholder for listing evaluations within an evaluation set. */
  @GET
  @Path("/apps/{appName}/eval_sets/{evalSetId}/evals")
  @Produces(MediaType.APPLICATION_JSON)
  public List<String> listEvalsInEvalSet(
      @PathParam("appName") String appName, @PathParam("evalSetId") String evalSetId) {
    log.warn("Endpoint /apps/{}/eval_sets/{}/evals is not implemented", appName, evalSetId);
    return Collections.emptyList();
  }

  /** Placeholder for running evaluations. */
  @POST
  @Path("/apps/{appName}/eval_sets/{evalSetId}/run-eval")
  @Produces(MediaType.APPLICATION_JSON)
  public List<RunEvalResult> runEval(
      @PathParam("appName") String appName,
      @PathParam("evalSetId") String evalSetId,
      RunEvalRequest req) {
    log.warn(
        "Endpoint /apps/{}/eval_sets/{}/run-eval is not implemented. Request details: evalIds={},"
            + " evalMetrics={}",
        appName,
        evalSetId,
        req.getEvalIds(),
        req.getEvalMetrics());
    return Collections.emptyList();
  }

  /**
   * Gets a specific evaluation result. (STUB - Not Implemented)
   *
   * @param appName The application name.
   * @param evalResultId The evaluation result ID.
   * @return A Response indicating the endpoint is not implemented.
   */
  @GET
  @Path("/apps/{appName}/eval_results/{evalResultId}")
  public Response getEvalResult(
      @PathParam("appName") String appName, @PathParam("evalResultId") String evalResultId) {
    log.warn("Endpoint /apps/{}/eval_results/{} (GET) is not implemented", appName, evalResultId);
    return Response.status(Response.Status.NOT_IMPLEMENTED)
        .entity(Collections.singletonMap("message", "Get evaluation result not implemented"))
        .build();
  }

  /**
   * Lists all evaluation results for an app. (STUB - Not Implemented)
   *
   * @param appName The application name.
   * @return An empty list, as this endpoint is not implemented.
   */
  @GET
  @Path("/apps/{appName}/eval_results")
  @Produces(MediaType.APPLICATION_JSON)
  public List<String> listEvalResults(@PathParam("appName") String appName) {
    log.warn("Endpoint /apps/{}/eval_results (GET) is not implemented", appName);
    return Collections.emptyList();
  }
}
