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

import com.google.adk.agents.BaseAgent;
import io.quarkus.runtime.Quarkus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class AdkWebServer {

  private static final Logger log = LoggerFactory.getLogger(AdkWebServer.class);

  private static volatile String overrideUiDir;

  @Inject AdkWebServerConfig config;

  public static void main(String[] args) {
    Quarkus.run(args);
    log.info("AdkWebServer application started successfully.");
  }

  public static void start(BaseAgent... agents) {
    AgentLoaderProducer.setStaticAgents(agents);
    System.setProperty("adk.agents.loader", "static");
    Quarkus.run();
  }

  public String getWebUiDir() {
    if (overrideUiDir != null) {
      return overrideUiDir;
    }
    return config.getWebUiDir();
  }

  public static void setWebUiDirOverride(String webUiDir) {
    overrideUiDir = webUiDir;
  }
}
