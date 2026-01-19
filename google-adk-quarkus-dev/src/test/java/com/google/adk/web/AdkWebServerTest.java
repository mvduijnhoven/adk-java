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
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

/**
 * Integration tests for the {@link AdkWebServer}.
 *
 * <p>These tests use RestAssured to simulate HTTP requests and then verify the expected responses
 * from the ADK API server.
 */
@QuarkusTest
public class AdkWebServerTest {

  @Test
  public void listApps_shouldReturnOkAndEmptyList() {
    given().when().get("/list-apps").then().statusCode(200).body(equalTo("[]"));
  }

  @Test
  public void createSession_shouldReturnCreated() {
    String sessionId =
        given()
            .contentType("application/json")
            .body("{}")
            .when()
            .post("/apps/test-app/users/test-user/sessions")
            .then()
            .statusCode(200)
            .body("appName", equalTo("test-app"))
            .body("userId", equalTo("test-user"))
            .body("id", notNullValue())
            .extract()
            .path("id");

    given()
        .when()
        .delete("/apps/test-app/users/test-user/sessions/" + sessionId)
        .then()
        .statusCode(204);
  }

  @Test
  public void createSessionWithId_shouldReturnCreated() {
    try {
      given()
          .contentType("application/json")
          .body("{}")
          .when()
          .post("/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(200)
          .body("appName", equalTo("test-app"))
          .body("userId", equalTo("test-user"))
          .body("id", equalTo("test-session"));
    } finally {
      given()
          .when()
          .delete("/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(204);
    }
  }

  @Test
  public void deleteSession_shouldReturnNoContent() {
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post("/apps/test-app/users/test-user/sessions/test-session-to-delete")
        .then()
        .statusCode(200);

    given()
        .when()
        .delete("/apps/test-app/users/test-user/sessions/test-session-to-delete")
        .then()
        .statusCode(204);
  }

  @Test
  public void getSession_shouldReturnOk() {
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post("/apps/test-app/users/test-user/sessions/test-session")
        .then()
        .statusCode(200);

    try {
      given()
          .when()
          .get("/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(200)
          .body("appName", equalTo("test-app"))
          .body("userId", equalTo("test-user"))
          .body("id", equalTo("test-session"));
    } finally {
      given()
          .when()
          .delete("/apps/test-app/users/test-user/sessions/test-session")
          .then()
          .statusCode(204);
    }
  }

  @Test
  public void listSessions_shouldReturnOk() {
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post("/apps/test-app/users/test-user/sessions/test-session-1")
        .then()
        .statusCode(200);
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post("/apps/test-app/users/test-user/sessions/test-session-2")
        .then()
        .statusCode(200);

    given()
        .when()
        .get("/apps/test-app/users/test-user/sessions")
        .then()
        .statusCode(200)
        .body("id", containsInAnyOrder("test-session-1", "test-session-2"));

    given()
        .when()
        .delete("/apps/test-app/users/test-user/sessions/test-session-1")
        .then()
        .statusCode(204);
    given()
        .when()
        .delete("/apps/test-app/users/test-user/sessions/test-session-2")
        .then()
        .statusCode(204);
  }
}
