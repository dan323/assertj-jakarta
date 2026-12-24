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
package io.github.dan323.assertj.jakarta.json.error;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.json.JsonValue;

/// Creates an error message indicating that a JSON value should be an object or an array.
///
/// @author dan323
public final class ShouldBeJsonStructure extends BasicErrorMessageFactory {

  /// Creates a new [ShouldBeJsonStructure].
  ///
  /// @param actual the actual value
  /// @return the created error message factory
  public static ErrorMessageFactory shouldBeJsonStructure(final JsonValue actual) {
    return new ShouldBeJsonStructure("%nExpecting actual:%n  %s%nto be a JSON object or array", actual);
  }

  private ShouldBeJsonStructure(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
