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

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

/// Creates an error message indicating that a constraint violation should be a violation of constraint which it does not.
///
/// @author dan323
public final class ShouldHaveConstraint extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveConstraint].
  ///
  /// @param actual the actual constraint violation
  /// @param expected the expected value
  /// @param found the value of the actual constraint violation
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveConstraint(final Object actual, final Class<?> expected, final Class<?> found) {
    return new ShouldHaveConstraint(actual, expected, found);
  }

  private ShouldHaveConstraint(final Object actual, final Object expected, final Object found) {
    super("%nExpecting actual:%n  %s%nto be a violation of constraint:%n  %s%nbut was:%n  %s", actual, expected, found);
  }

}
