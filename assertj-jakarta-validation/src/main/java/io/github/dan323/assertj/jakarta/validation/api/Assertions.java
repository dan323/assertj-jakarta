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

import java.util.Collection;
import java.util.List;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/// The entry point for all Jakarta Validation assertions.
///
/// @author dan323
public class Assertions implements InstanceOfAssertFactories {

  /// Creates an assertion for the given constraint violations, as returned by
  /// [jakarta.validation.Validator#validate(Object, Class...)].
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value
  /// @return the created assertion
  public static <T> ConstraintViolationsAssert<T> assertThat(final Set<ConstraintViolation<T>> actual) {
    return new ConstraintViolationsAssert<>(actual);
  }

  /// Creates an assertion for any other collection of constraint violations.
  /// It offers the `Iterable` assertions, but not those which AssertJ only has for a [Collection], such as `isUnmodifiable`.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayDeque<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasViolation("email");
  ///
  /// // this assertion fails
  /// assertThat(violations).hasViolation("name");
  /// ```
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value
  /// @return the created assertion
  public static <T> ConstraintViolationsAssert<T> assertThat(final Collection<? extends ConstraintViolation<T>> actual) {
    return new ConstraintViolationsAssert<>(actual);
  }

  /// Creates an assertion for a list of constraint violations, which also offers the assertions of a [List].
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasViolation("email");
  ///
  /// // this assertion fails
  /// assertThat(violations).hasViolation("name");
  /// ```
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value
  /// @return the created assertion
  public static <T> ConstraintViolationListAssert<T> assertThat(final List<? extends ConstraintViolation<T>> actual) {
    return new ConstraintViolationListAssert<>(actual);
  }

  /// Creates an assertion for the given [ConstraintViolation].
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value
  /// @return the created assertion
  public static <T> ConstraintViolationAssert<T> assertThat(final ConstraintViolation<T> actual) {
    return new ConstraintViolationAssert<>(actual);
  }

  /// Creates an assertion for the given [ConstraintViolationException].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static ConstraintViolationExceptionAssert assertThat(final ConstraintViolationException actual) {
    return new ConstraintViolationExceptionAssert(actual);
  }

  /// protected to avoid direct instantiation but allowing subclassing.
  protected Assertions() {
    // empty
  }

}
