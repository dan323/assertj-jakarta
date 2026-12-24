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

import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolation.shouldHaveViolation;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldNotHaveViolation.shouldNotHaveViolation;
import static java.util.Objects.requireNonNull;

import java.lang.annotation.Annotation;
import java.util.stream.StreamSupport;

import org.assertj.core.api.AbstractIterableAssert;
import org.assertj.core.api.ObjectAssert;

import jakarta.validation.ConstraintViolation;

/// Assertions for a group of [ConstraintViolation]s.
///
/// To create an instance of this class, invoke [Assertions#assertThat(java.util.Set)].
///
/// @param <T> the type of the validated bean
/// @author dan323
public class ConstraintViolationsAssert<T> extends
    AbstractIterableAssert<ConstraintViolationsAssert<T>, Iterable<? extends ConstraintViolation<T>>, ConstraintViolation<T>, ObjectAssert<ConstraintViolation<T>>> {

  /// Creates a new assertion for the given constraint violations.
  ///
  /// @param actual the actual value
  protected ConstraintViolationsAssert(final Iterable<? extends ConstraintViolation<T>> actual) {
    super(actual, ConstraintViolationsAssert.class);
  }

  /// Verifies that the given constraint is violated at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// Set<ConstraintViolation<User>> violations = validator.validate(new User("Ada", "not an email"));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasViolation("email", Email.class);
  ///
  /// // this assertion fails
  /// assertThat(violations).hasViolation("name", NotBlank.class);
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @param constraint the constraint annotation type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the path or the constraint is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the constraint is not violated at the given path.
  public ConstraintViolationsAssert<T> hasViolation(String path, Class<? extends Annotation> constraint) {
    requireNonNull(path, "The path to look for should not be null");
    requireNonNull(constraint, "The constraint to look for should not be null");
    isNotNull();
    boolean found = StreamSupport.stream(actual.spliterator(), false)
                                 .anyMatch(violation -> isAt(violation, path)
                                                        && violation.getConstraintDescriptor().getAnnotation()
                                                                    .annotationType() == constraint);
    if (!found) {
      throw assertionError(shouldHaveViolation(actual, path, constraint));
    }
    return myself;
  }

  /// Verifies that there is no violation at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// Set<ConstraintViolation<User>> violations = validator.validate(new User("Ada", "not an email"));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasNoViolationsAt("name");
  ///
  /// // this assertion fails
  /// assertThat(violations).hasNoViolationsAt("email");
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the path is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is a violation at the given path.
  public ConstraintViolationsAssert<T> hasNoViolationsAt(String path) {
    requireNonNull(path, "The path to look for should not be null");
    isNotNull();
    if (StreamSupport.stream(actual.spliterator(), false).anyMatch(violation -> isAt(violation, path))) {
      throw assertionError(shouldNotHaveViolation(actual, path));
    }
    return myself;
  }

  @Override
  protected ObjectAssert<ConstraintViolation<T>> toAssert(ConstraintViolation<T> value, String description) {
    return new ObjectAssert<>(value).as(description);
  }

  @Override
  protected ConstraintViolationsAssert<T> newAbstractIterableAssert(Iterable<? extends ConstraintViolation<T>> iterable) {
    return new ConstraintViolationsAssert<>(iterable);
  }

  private boolean isAt(ConstraintViolation<T> violation, String path) {
    return violation.getPropertyPath().toString().equals(path);
  }

}
