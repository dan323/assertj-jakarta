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

import org.assertj.core.api.AbstractThrowableAssert;

import jakarta.ws.rs.WebApplicationException;

/// Assertions for [WebApplicationException] and its subclasses, including all the assertions available for a [Throwable].
///
/// To create an instance of this class, invoke [Assertions#assertThat(WebApplicationException)].
///
/// @author dan323
public class WebApplicationExceptionAssert
    extends AbstractThrowableAssert<WebApplicationExceptionAssert, WebApplicationException> {

  /// Creates a new assertion for the given [WebApplicationException].
  ///
  /// @param actual the actual value
  protected WebApplicationExceptionAssert(final WebApplicationException actual) {
    super(actual, WebApplicationExceptionAssert.class);
  }

  /// Navigates to the response of the exception.
  ///
  /// Example:
  ///
  /// ```java
  /// var exception = new NotFoundException("No such user");
  ///
  /// // this assertion succeeds
  /// assertThat(exception).response().hasStatus(404);
  ///
  /// // this assertion fails
  /// assertThat(exception).response().isSuccessful();
  /// ```
  ///
  /// @return a new assertion object for the response.
  /// @throws AssertionError if the actual [WebApplicationException] is `null`.
  public ResponseAssert response() {
    isNotNull();
    var assertion = new ResponseAssert(actual.getResponse());
    assertion.getWritableAssertionInfo().description(info.description());
    assertion.getWritableAssertionInfo().overridingErrorMessage(info.overridingErrorMessage());
    assertion.getWritableAssertionInfo().useRepresentation(info.representation());
    return assertion;
  }

}
