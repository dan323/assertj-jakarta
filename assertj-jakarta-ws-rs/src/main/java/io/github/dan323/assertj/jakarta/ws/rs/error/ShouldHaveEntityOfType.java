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

import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;

/// Creates an error message indicating that a response should have an entity of a given type.
///
/// @author dan323
public final class ShouldHaveEntityOfType extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveEntityOfType].
  ///
  /// @param actual the actual response
  /// @param type the expected type
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveEntityOfType(final Response actual, final Class<?> type) {
    return new ShouldHaveEntityOfType("%nExpecting actual:%n  %s%nto have an entity of type:%n  %s", actual, type);
  }

  /// Creates a new [ShouldHaveEntityOfType].
  ///
  /// @param actual the actual response
  /// @param type the expected generic type
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveEntityOfType(final Response actual, final GenericType<?> type) {
    return new ShouldHaveEntityOfType("%nExpecting actual:%n  %s%nto have an entity of type:%n  %s", actual,
                                      type.getType());
  }

  private ShouldHaveEntityOfType(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
