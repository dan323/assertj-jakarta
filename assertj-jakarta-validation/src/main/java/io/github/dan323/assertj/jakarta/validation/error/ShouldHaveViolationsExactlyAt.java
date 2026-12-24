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
package io.github.dan323.assertj.jakarta.validation.error;

import java.util.Set;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

/// Creates an error message indicating that constraint violations should be at exactly the given paths.
///
/// @author dan323
public final class ShouldHaveViolationsExactlyAt extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveViolationsExactlyAt].
  ///
  /// @param actual the actual
  /// @param expected the expected
  /// @param found the found
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveViolationsExactlyAt(final Object actual, final Set<String> expected,
                                                                  final Set<String> found) {
    return new ShouldHaveViolationsExactlyAt("%nExpecting actual:%n  %s%nto have violations exactly at paths:%n  %s%nbut had violations at:%n  %s",
                                             actual, expected, found);
  }

  private ShouldHaveViolationsExactlyAt(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
