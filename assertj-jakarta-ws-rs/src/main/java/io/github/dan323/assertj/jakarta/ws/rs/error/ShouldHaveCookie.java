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
package io.github.dan323.assertj.jakarta.ws.rs.error;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.ws.rs.core.Response;

/// Creates an error message indicating that a response should have a cookie with a given value.
///
/// @author dan323
public final class ShouldHaveCookie extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveCookie].
  ///
  /// @param actual the actual
  /// @param name the name
  /// @param value the value
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveCookie(final Response actual, final String name, final String value) {
    return new ShouldHaveCookie("%nExpecting actual:%n  %s%nto have cookie:%n  %s%nwith value:%n  %s%nbut its cookies were:%n  %s",
                                actual, name, value, actual.getCookies());
  }

  private ShouldHaveCookie(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
