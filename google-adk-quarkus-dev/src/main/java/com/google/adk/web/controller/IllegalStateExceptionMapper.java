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

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;

@Provider
public class IllegalStateExceptionMapper implements ExceptionMapper<IllegalStateException> {

  @Override
  public Response toResponse(IllegalStateException exception) {
    int status = Response.Status.INTERNAL_SERVER_ERROR.getStatusCode();
    String message = exception.getMessage() != null ? exception.getMessage() : "Internal error";
    if (message.toLowerCase().contains("not found")) {
      status = Response.Status.NOT_FOUND.getStatusCode();
    } else if (message.toLowerCase().contains("already exists")) {
      status = Response.Status.BAD_REQUEST.getStatusCode();
    }
    return Response.status(status).entity(Map.of("message", message)).build();
  }
}
