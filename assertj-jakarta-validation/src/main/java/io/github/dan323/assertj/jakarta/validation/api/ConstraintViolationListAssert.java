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

import static io.github.dan323.assertj.jakarta.validation.api.AssertionStates.withStateForDelegation;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

import org.assertj.core.api.AbstractListAssert;

import jakarta.validation.ConstraintViolation;

/// Assertions for a [List] of [ConstraintViolation]s, including all the assertions available for a [List].
/// The violation assertions behave as those of [ConstraintViolationsAssert].
///
/// To create an instance of this class, invoke [Assertions#assertThat(List)].
///
/// @param <T> the type of the validated bean
/// @author dan323
public class ConstraintViolationListAssert<T> extends
    AbstractListAssert<ConstraintViolationListAssert<T>, List<? extends ConstraintViolation<T>>, ConstraintViolation<T>, ConstraintViolationAssert<T>> {

  /// Creates a new assertion for the given constraint violations.
  ///
  /// @param actual the actual value
  protected ConstraintViolationListAssert(final List<? extends ConstraintViolation<T>> actual) {
    super(actual, ConstraintViolationListAssert.class);
  }

  /// Verifies that the constraint violations contain a violation at the given property path, whatever the constraint.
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
  /// @param path the property path, such as `address.city`.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is no violation at the given path.
  public ConstraintViolationListAssert<T> hasViolation(String path) {
    violations().hasViolation(path);
    return myself;
  }

  /// Verifies that the given constraint is violated at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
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
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the constraint is not violated at the given path.
  public ConstraintViolationListAssert<T> hasViolation(String path, Class<? extends Annotation> constraint) {
    violations().hasViolation(path, constraint);
    return myself;
  }

  /// Verifies that there is no violation at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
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
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is a violation at the given path.
  public ConstraintViolationListAssert<T> hasNoViolationsAt(String path) {
    violations().hasNoViolationsAt(path);
    return myself;
  }

  /// Verifies that the constraint violations do not contain a violation of the given constraint at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).doesNotHaveViolation("email", NotBlank.class);
  ///
  /// // this assertion fails
  /// assertThat(violations).doesNotHaveViolation("email", Email.class);
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @param constraint the constraint annotation type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the constraint is violated at the given path.
  public ConstraintViolationListAssert<T> doesNotHaveViolation(String path, Class<? extends Annotation> constraint) {
    violations().doesNotHaveViolation(path, constraint);
    return myself;
  }

  /// Verifies that the constraint violations contain a violation with the given interpolated message at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasViolationWithMessage("email", "not a valid email");
  ///
  /// // this assertion fails
  /// assertThat(violations).hasViolationWithMessage("email", "other");
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @param message the interpolated message.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is no such violation.
  public ConstraintViolationListAssert<T> hasViolationWithMessage(String path, String message) {
    violations().hasViolationWithMessage(path, message);
    return myself;
  }

  /// Verifies that the constraint violations are at exactly the given property paths, in any order and however many there are at
  /// each path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).hasViolationsExactlyAt("email");
  ///
  /// // this assertion fails
  /// assertThat(violations).hasViolationsExactlyAt("name");
  /// ```
  ///
  /// @param paths the property paths.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the violated paths differ from the given ones.
  public ConstraintViolationListAssert<T> hasViolationsExactlyAt(String... paths) {
    violations().hasViolationsExactlyAt(paths);
    return myself;
  }

  /// Navigates to the only violation at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).violation("email").hasInvalidValue("not an email");
  ///
  /// // this assertion fails
  /// assertThat(violations).violation("name");
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @return a new assertion object for the violation.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if no violation or more than one matches.
  public ConstraintViolationAssert<T> violation(String path) {
    return violations().violation(path);
  }

  /// Navigates to the only violation of the given constraint at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = new ArrayList<>(validator.validate(new User("Ada", "not an email")));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).violation("email", Email.class).hasInvalidValue("not an email");
  ///
  /// // this assertion fails
  /// assertThat(violations).violation("email", NotBlank.class);
  /// ```
  ///
  /// @param path the property path, such as `address.city`.
  /// @param constraint the constraint annotation type.
  /// @return a new assertion object for the violation.
  /// @throws NullPointerException if an argument is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if no violation or more than one matches.
  public ConstraintViolationAssert<T> violation(String path, Class<? extends Annotation> constraint) {
    return violations().violation(path, constraint);
  }

  @Override
  protected ConstraintViolationAssert<T> toAssert(ConstraintViolation<T> value, String description) {
    return new ConstraintViolationAssert<>(value).as(description);
  }

  @Override
  protected ConstraintViolationListAssert<T> newAbstractIterableAssert(Iterable<? extends ConstraintViolation<T>> iterable) {
    List<ConstraintViolation<T>> violations = new ArrayList<>();
    iterable.forEach(violations::add);
    return new ConstraintViolationListAssert<>(violations);
  }

  private ConstraintViolationsAssert<T> violations() {
    return withStateForDelegation(info, new ConstraintViolationsAssert<>(actual));
  }

}
