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

/// Creates an error message indicating that a JSON value should not have a value at a given JSON Pointer.
///
/// @author dan323
public final class ShouldNotHaveValueAt extends BasicErrorMessageFactory {

  /// Creates a new [ShouldNotHaveValueAt].
  ///
  /// @param actual the actual
  /// @param pointer the pointer
  /// @return the created error message factory
  public static ErrorMessageFactory shouldNotHaveValueAt(final JsonValue actual, final String pointer) {
    return new ShouldNotHaveValueAt("%nExpecting actual:%n  %s%nnot to have a value at:%n  %s", actual, pointer);
  }

  private ShouldNotHaveValueAt(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
