/*
 * Copyright 2012-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.dan323.assertj.jakarta.ws.rs.api;

import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveHeader.shouldHaveHeader;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveMediaType.shouldHaveMediaType;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveStatus.shouldHaveStatus;
import static java.util.Objects.requireNonNull;

import java.util.List;

import org.assertj.core.api.AbstractAssert;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/// Assertions for [Response].
///
/// To create an instance of this class, invoke [Assertions#assertThat(Response)].
///
/// @author dan323
public class ResponseAssert extends AbstractAssert<ResponseAssert, Response> {

  /// Creates a new assertion for the given [Response].
  ///
  /// @param actual the actual value
  protected ResponseAssert(final Response actual) {
    super(actual, ResponseAssert.class);
  }

  /// Verifies that the actual [Response] has the given status.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasStatus(200);
  ///
  /// // this assertion fails
  /// assertThat(response).hasStatus(404);
  /// ```
  ///
  /// @param status the expected status code.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual status is different.
  public ResponseAssert hasStatus(int status) {
    isNotNull();
    if (actual.getStatus() != status) {
      throw assertionError(shouldHaveStatus(actual, status));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has the given status.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasStatus(Response.Status.OK);
  ///
  /// // this assertion fails
  /// assertThat(response).hasStatus(Response.Status.NOT_FOUND);
  /// ```
  ///
  /// @param status the expected status.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the given status is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual status is different.
  public ResponseAssert hasStatus(Response.Status status) {
    requireNonNull(status, "The expected status should not be null");
    return hasStatus(status.getStatusCode());
  }

  /// Verifies that the actual [Response] has the given media type, ignoring parameters such as `charset`.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasMediaType(MediaType.APPLICATION_JSON_TYPE);
  ///
  /// // this assertion fails
  /// assertThat(response).hasMediaType(MediaType.TEXT_PLAIN_TYPE);
  /// ```
  ///
  /// @param expected the expected media type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected media type is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual media type is absent or different.
  public ResponseAssert hasMediaType(MediaType expected) {
    requireNonNull(expected, "The expected media type should not be null");
    isNotNull();
    MediaType mediaType = actual.getMediaType();
    if (mediaType == null || !mediaType.getType().equalsIgnoreCase(expected.getType())
        || !mediaType.getSubtype().equalsIgnoreCase(expected.getSubtype())) {
      throw assertionError(shouldHaveMediaType(actual, expected));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has a header with the given value among its values.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasHeader("X-Id", "42");
  ///
  /// // this assertion fails
  /// assertThat(response).hasHeader("X-Id", "7");
  /// ```
  ///
  /// @param name the header name.
  /// @param value the expected value.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the name or the value is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the header is absent or does not have the given value.
  public ResponseAssert hasHeader(String name, String value) {
    requireNonNull(name, "The header name should not be null");
    requireNonNull(value, "The header value should not be null");
    isNotNull();
    List<String> values = actual.getStringHeaders().get(name);
    if (values == null || !values.contains(value)) {
      throw assertionError(shouldHaveHeader(actual, name, value, values));
    }
    return myself;
  }

}
