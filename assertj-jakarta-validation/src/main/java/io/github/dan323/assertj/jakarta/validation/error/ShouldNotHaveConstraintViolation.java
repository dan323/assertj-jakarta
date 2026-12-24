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

/// Creates an error message indicating that constraint violations should not contain a given violation.
///
/// @author dan323
public final class ShouldNotHaveConstraintViolation extends BasicErrorMessageFactory {

  /// Creates a new [ShouldNotHaveConstraintViolation].
  ///
  /// @param actual the actual
  /// @param path the path
  /// @param constraint the constraint
  /// @return the created error message factory
  public static ErrorMessageFactory shouldNotHaveConstraintViolation(final Object actual, final String path,
                                                                     final Class<? extends Annotation> constraint) {
    return new ShouldNotHaveConstraintViolation("%nExpecting actual:%n  %s%nnot to contain a violation of:%n  %s%nat path:%n  %s",
                                                actual, constraint, path);
  }

  private ShouldNotHaveConstraintViolation(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
