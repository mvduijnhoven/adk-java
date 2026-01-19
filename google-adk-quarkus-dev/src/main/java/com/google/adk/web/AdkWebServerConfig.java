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
package com.google.adk.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.adk.JsonBaseModel;
import com.google.adk.artifacts.BaseArtifactService;
import com.google.adk.artifacts.InMemoryArtifactService;
import com.google.adk.memory.BaseMemoryService;
import com.google.adk.memory.InMemoryMemoryService;
import com.google.adk.sessions.BaseSessionService;
import com.google.adk.sessions.InMemorySessionService;
import com.google.adk.web.config.AdkWebConfig;
import io.quarkus.arc.Unremovable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class AdkWebServerConfig {

  private static final Logger log = LoggerFactory.getLogger(AdkWebServerConfig.class);

  @Inject AdkWebConfig adkWebConfig;

  @Produces
  @ApplicationScoped
  @Unremovable
  public BaseSessionService sessionService() {
    log.info("Using InMemorySessionService");
    return new InMemorySessionService();
  }

  @Produces
  @ApplicationScoped
  @Unremovable
  public BaseArtifactService artifactService() {
    log.info("Using InMemoryArtifactService");
    return new InMemoryArtifactService();
  }

  @Produces
  @ApplicationScoped
  @Unremovable
  public BaseMemoryService memoryService() {
    log.info("Using InMemoryMemoryService");
    return new InMemoryMemoryService();
  }

  @Produces
  @ApplicationScoped
  public ObjectMapper objectMapper() {
    return JsonBaseModel.getMapper();
  }

  public String getWebUiDir() {
    if (adkWebConfig != null && adkWebConfig.ui() != null) {
      return adkWebConfig.ui().dir();
    }
    return null;
  }
}
