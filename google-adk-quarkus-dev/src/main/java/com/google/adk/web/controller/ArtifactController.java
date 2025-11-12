/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.adk.web.controller;

import com.google.adk.artifacts.BaseArtifactService;
import com.google.adk.artifacts.ListArtifactsResponse;
import com.google.common.collect.ImmutableList;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.InternalServerErrorException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Controller handling artifact-related API endpoints. */
@Path("/api")
@ApplicationScoped
public class ArtifactController {

  private static final Logger log = LoggerFactory.getLogger(ArtifactController.class);

  private final BaseArtifactService artifactService;

  @Inject
  public ArtifactController(BaseArtifactService artifactService) {
    this.artifactService = artifactService;
  }

  /**
   * Loads the latest or a specific version of an artifact associated with a session.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @param artifactName The name of the artifact.
   * @param version Optional specific version number. If null, loads the latest.
   * @return The artifact content as a Part object.
   * @throws NotFoundException if the artifact is not found.
   */
  @GET
  @Path("/apps/{appName}/users/{userId}/sessions/{sessionId}/artifacts/{artifactName}")
  @Produces(MediaType.APPLICATION_JSON)
  public Part loadArtifact(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId,
      @PathParam("artifactName") String artifactName,
      @QueryParam("version") Integer version) {
    String versionStr = (version == null) ? "latest" : String.valueOf(version);
    log.info(
        "Request received to load artifact: app={}, user={}, session={}, artifact={}, version={}",
        appName,
        userId,
        sessionId,
        artifactName,
        versionStr);

    Maybe<Part> artifactMaybe =
        artifactService.loadArtifact(
            appName, userId, sessionId, artifactName, Optional.ofNullable(version));

    Part artifact = artifactMaybe.blockingGet();

    if (artifact == null) {
      log.warn(
          "Artifact not found: app={}, user={}, session={}, artifact={}, version={}",
          appName,
          userId,
          sessionId,
          artifactName,
          versionStr);
      throw new NotFoundException("Artifact not found");
    }
    log.debug("Artifact {} version {} loaded successfully.", artifactName, versionStr);
    return artifact;
  }

  /**
   * Loads a specific version of an artifact.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @param artifactName The name of the artifact.
   * @param versionId The specific version number.
   * @return The artifact content as a Part object.
   * @throws NotFoundException if the artifact version is not found.
   */
  @GET
  @Path(
      "/apps/{appName}/users/{userId}/sessions/{sessionId}/artifacts/{artifactName}/versions/{versionId}")
  @Produces(MediaType.APPLICATION_JSON)
  public Part loadArtifactVersion(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId,
      @PathParam("artifactName") String artifactName,
      @PathParam("versionId") int versionId) {
    log.info(
        "Request received to load artifact version: app={}, user={}, session={}, artifact={},"
            + " version={}",
        appName,
        userId,
        sessionId,
        artifactName,
        versionId);

    Maybe<Part> artifactMaybe =
        artifactService.loadArtifact(
            appName, userId, sessionId, artifactName, Optional.of(versionId));

    Part artifact = artifactMaybe.blockingGet();

    if (artifact == null) {
      log.warn(
          "Artifact version not found: app={}, user={}, session={}, artifact={}, version={}",
          appName,
          userId,
          sessionId,
          artifactName,
          versionId);
      throw new NotFoundException("Artifact version not found");
    }
    log.debug("Artifact {} version {} loaded successfully.", artifactName, versionId);
    return artifact;
  }

  /**
   * Lists the names of all artifacts associated with a session.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @return A list of artifact names.
   */
  @GET
  @Path("/apps/{appName}/users/{userId}/sessions/{sessionId}/artifacts")
  @Produces(MediaType.APPLICATION_JSON)
  public List<String> listArtifactNames(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId) {
    log.info(
        "Request received to list artifact names for app={}, user={}, session={}",
        appName,
        userId,
        sessionId);

    Single<ListArtifactsResponse> responseSingle =
        artifactService.listArtifactKeys(appName, userId, sessionId);

    ListArtifactsResponse response = responseSingle.blockingGet();
    List<String> filenames =
        (response != null && response.filenames() != null)
            ? response.filenames()
            : Collections.emptyList();
    log.info("Found {} artifact names for session {}", filenames.size(), sessionId);
    return filenames;
  }

  /**
   * Lists the available versions for a specific artifact.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @param artifactName The name of the artifact.
   * @return A list of version numbers (integers).
   */
  @GET
  @Path("/apps/{appName}/users/{userId}/sessions/{sessionId}/artifacts/{artifactName}/versions")
  @Produces(MediaType.APPLICATION_JSON)
  public List<Integer> listArtifactVersions(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId,
      @PathParam("artifactName") String artifactName) {
    log.info(
        "Request received to list versions for artifact: app={}, user={}, session={},"
            + " artifact={}",
        appName,
        userId,
        sessionId,
        artifactName);

    Single<ImmutableList<Integer>> versionsSingle =
        artifactService.listVersions(appName, userId, sessionId, artifactName);
    ImmutableList<Integer> versions = versionsSingle.blockingGet();
    log.info(
        "Found {} versions for artifact {}", versions != null ? versions.size() : 0, artifactName);
    return versions != null ? versions : Collections.emptyList();
  }

  /**
   * Deletes an artifact and all its versions.
   *
   * @param appName The application name.
   * @param userId The user ID.
   * @param sessionId The session ID.
   * @param artifactName The name of the artifact to delete.
   * @return A response with status NO_CONTENT on success.
   * @throws InternalServerErrorException if deletion fails.
   */
  @DELETE
  @Path("/apps/{appName}/users/{userId}/sessions/{sessionId}/artifacts/{artifactName}")
  public Response deleteArtifact(
      @PathParam("appName") String appName,
      @PathParam("userId") String userId,
      @PathParam("sessionId") String sessionId,
      @PathParam("artifactName") String artifactName) {
    log.info(
        "Request received to delete artifact: app={}, user={}, session={}, artifact={}",
        appName,
        userId,
        sessionId,
        artifactName);

    try {
      artifactService.deleteArtifact(appName, userId, sessionId, artifactName).blockingAwait();
      log.info("Artifact deleted successfully: {}", artifactName);
      return Response.noContent().build();
    } catch (Exception e) {
      log.error("Error deleting artifact {}", artifactName, e);
      throw new InternalServerErrorException("Error deleting artifact", e);
    }
  }
}
