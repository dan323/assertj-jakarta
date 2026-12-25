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

import java.lang.annotation.Annotation;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

/// Creates an error message indicating that only one constraint violation should match.
///
/// @author dan323
public final class ShouldHaveSingleViolation extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveSingleViolation] for a path.
  ///
  /// @param actual the actual constraint violations
  /// @param path the path
  /// @param found the matching violations
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveSingleViolation(final Object actual, final String path, final Object found) {
    return new ShouldHaveSingleViolation("%nExpecting actual:%n  %s%nto contain only one violation at path:%n  %s%nbut found:%n  %s",
                                         actual, path, found);
  }

  /// Creates a new [ShouldHaveSingleViolation] for a path and a constraint.
  ///
  /// @param actual the actual constraint violations
  /// @param path the path
  /// @param constraint the constraint
  /// @param found the matching violations
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveSingleViolation(final Object actual, final String path,
                                                              final Class<? extends Annotation> constraint, final Object found) {
    return new ShouldHaveSingleViolation("%nExpecting actual:%n  %s%nto contain only one violation of %s at path:%n  %s%nbut found:%n  %s",
                                         actual, constraint, path, found);
  }

  private ShouldHaveSingleViolation(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
