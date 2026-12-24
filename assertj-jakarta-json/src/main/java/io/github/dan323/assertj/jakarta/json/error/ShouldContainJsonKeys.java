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

import java.util.Set;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.json.JsonValue;

/// Creates an error message indicating that a JSON object should contain given keys.
///
/// @author dan323
public final class ShouldContainJsonKeys extends BasicErrorMessageFactory {

  /// Creates a new [ShouldContainJsonKeys].
  ///
  /// @param actual the actual
  /// @param missing the missing
  /// @return the created error message factory
  public static ErrorMessageFactory shouldContainJsonKeys(final JsonValue actual, final Set<String> missing) {
    return new ShouldContainJsonKeys("%nExpecting actual:%n  %s%nto contain the keys that are missing:%n  %s", actual, missing);
  }

  private ShouldContainJsonKeys(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
