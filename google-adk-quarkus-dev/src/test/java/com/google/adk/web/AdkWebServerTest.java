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

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.is;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for the ADK Web Server.
 *
 * <p>These tests use RestAssured to simulate HTTP requests and then verify the expected responses
 * from the ADK API server.
 *
 * @author <a href="http://www.vorburger.ch">Michael Vorburger.ch</a>, with Google Gemini Code
 *     Assist in Agent mode
 */
@QuarkusTest
public class AdkWebServerTest {

  @Test
  public void listApps_shouldReturnOkAndEmptyList() {
    given().when().get("/api/list-apps").then().statusCode(200).body(is("[]"));
  }

  @Test
  public void createSession_shouldReturnCreated() {
    var responseBody =
        given()
            .contentType(ContentType.JSON)
            .body("{}")
            .when()
            .post("/api/apps/test-app/users/test-user/sessions")
            .then()
            .statusCode(200)
            .body("appName", is("test-app"))
            .body("userId", is("test-user"))
            .extract()
            .body()
            .asString();

    var sessionId = com.jayway.jsonpath.JsonPath.read(responseBody, "$.id");
    given().when().delete("/api/apps/test-app/users/test-user/sessions/" + sessionId);
  }

  @Test
  public void createSessionWithId_shouldReturnCreated() {
    try {
      given()
          .contentType(ContentType.JSON)
          .body("{}")
          .when()
          .post("/api/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(200)
          .body("appName", is("test-app"))
          .body("userId", is("test-user"))
          .body("id", is("test-session"));
    } finally {
      given().when().delete("/api/apps/test-app/users/test-user/sessions/test-session");
    }
  }

  @Test
  public void deleteSession_shouldReturnNoContent() {
    given()
        .contentType(ContentType.JSON)
        .body("{}")
        .when()
        .post("/api/apps/test-app/users/test-user/sessions/test-session-to-delete");

    given()
        .when()
        .delete("/api/apps/test-app/users/test-user/sessions/test-session-to-delete")
        .then()
        .statusCode(204);
  }

  @Test
  public void getSession_shouldReturnOk() {
    given()
        .contentType(ContentType.JSON)
        .body("{}")
        .when()
        .post("/api/apps/test-app/users/test-user/sessions/test-session");

    try {
      given()
          .when()
          .get("/api/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(200)
          .body("appName", is("test-app"))
          .body("userId", is("test-user"))
          .body("id", is("test-session"));
    } finally {
      given().when().delete("/api/apps/test-app/users/test-user/sessions/test-session");
    }
  }

  @Test
  public void listSessions_shouldReturnOk() {
    given()
        .contentType(ContentType.JSON)
        .body("{}")
        .when()
        .post("/api/apps/test-app/users/test-user/sessions/test-session-1");
    given()
        .contentType(ContentType.JSON)
        .body("{}")
        .when()
        .post("/api/apps/test-app/users/test-user/sessions/test-session-2");

    given()
        .when()
        .get("/api/apps/test-app/users/test-user/sessions")
        .then()
        .statusCode(200)
        .body("id", containsInAnyOrder("test-session-1", "test-session-2"));

    given().when().delete("/api/apps/test-app/users/test-user/sessions/test-session-1");
    given().when().delete("/api/apps/test-app/users/test-user/sessions/test-session-2");
  }
}
