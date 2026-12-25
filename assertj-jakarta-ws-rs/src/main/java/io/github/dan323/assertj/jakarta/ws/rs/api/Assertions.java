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

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

/// The entry point for all Jakarta RESTful Web Services assertions.
///
/// @author dan323
public class Assertions implements InstanceOfAssertFactories {

  /// Creates an assertion for the given [Response].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static ResponseAssert assertThat(final Response actual) {
    return new ResponseAssert(actual);
  }

  /// Creates an assertion for the given [WebApplicationException] or one of its subclasses.
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static WebApplicationExceptionAssert assertThat(final WebApplicationException actual) {
    return new WebApplicationExceptionAssert(actual);
  }

  /// protected to avoid direct instantiation but allowing subclassing.
  protected Assertions() {
    // empty
  }

}
