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
package io.github.dan323.assertj.jakarta.validation.api;

import static io.github.dan323.assertj.jakarta.validation.api.AssertionStates.withStateOf;

import org.assertj.core.api.AbstractThrowableAssert;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/// Assertions for [ConstraintViolationException], including all the assertions available for a [Throwable].
///
/// To create an instance of this class, invoke [Assertions#assertThat(ConstraintViolationException)].
///
/// @author dan323
public class ConstraintViolationExceptionAssert
    extends AbstractThrowableAssert<ConstraintViolationExceptionAssert, ConstraintViolationException> {

  /// Creates a new assertion for the given [ConstraintViolationException].
  ///
  /// @param actual the actual value
  protected ConstraintViolationExceptionAssert(final ConstraintViolationException actual) {
    super(actual, ConstraintViolationExceptionAssert.class);
  }

  /// Navigates to the constraint violations of the exception.
  ///
  /// Example:
  ///
  /// ```java
  /// var exception = new ConstraintViolationException(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(exception).constraintViolations().hasViolation("email", Email.class);
  ///
  /// // this assertion fails
  /// assertThat(exception).constraintViolations().isEmpty();
  /// ```
  ///
  /// @return a new assertion object for the constraint violations.
  /// @throws AssertionError if the actual [ConstraintViolationException] is `null`.
  @SuppressWarnings("unchecked") // the exception does not keep the bean type
  public ConstraintViolationsAssert<Object> constraintViolations() {
    isNotNull();
    Iterable<? extends ConstraintViolation<Object>> violations = (Iterable<? extends ConstraintViolation<Object>>) (Iterable<?>) actual.getConstraintViolations();
    return withStateOf(info, new ConstraintViolationsAssert<>(violations));
  }

}
