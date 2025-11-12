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
 * See the License for the 'License' specific language governing permissions and
 * limitations under the License.
 */

package com.google.adk.web;

import static io.restassured.RestAssured.given;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Integration tests for the ADK Web Server UI.
 *
 * @author <a href="http://www.vorburger.ch">Michael Vorburger.ch</a>, with Google Gemini Code
 *     Assist in Agent mode
 */
@QuarkusTest
public class AdkWebServerUITest {

  @Test
  public void rootShouldRedirectToDevUi() {
    given().when().get("/").then().statusCode(302).header("Location", is("/dev-ui"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"/dev-ui", "/dev-ui/"})
  public void devUiEndpointsShouldReturnOk(String path) {
    given().when().get(path).then().statusCode(200);
  }

  @Test
  public void nonExistentUiPageShouldReturnNotFound() {
    given().when().get("/non-existent-page").then().statusCode(404);
  }
}
