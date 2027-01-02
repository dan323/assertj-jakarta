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
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveSingleViolation.shouldHaveSingleViolation;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolation.shouldHaveViolation;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolationAt.shouldHaveViolationAt;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolationWithMessage.shouldHaveViolationWithMessage;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolationsExactlyAt.shouldHaveViolationsExactlyAt;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldNotHaveConstraintViolation.shouldNotHaveConstraintViolation;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldNotHaveViolation.shouldNotHaveViolation;
import static java.util.Objects.requireNonNull;

import java.lang.annotation.Annotation;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.assertj.core.api.AbstractIterableAssert;

import jakarta.validation.ConstraintViolation;

/// Assertions for a group of [ConstraintViolation]s.
///
/// To create an instance of this class, invoke [Assertions#assertThat(java.util.Set)].
///
/// The property paths given to these assertions are compared as text with the whole of `getPropertyPath().toString()`.
/// The validation provider writes that text, including nodes for the elements of containers.
/// With Hibernate Validator, the path of an invalid element of a `List<@NotBlank String> tags` is `tags[0].<list element>`,
/// which `tags[0]` does not match:
///
/// ```java
/// // this assertion succeeds
/// assertThat(violations).hasViolation("tags[0].<list element>");
///
/// // this assertion fails
/// assertThat(violations).hasViolation("tags[0]");
/// ```
///
/// @param <T> the type of the validated bean
/// @author dan323
public class ConstraintViolationsAssert<T> extends
    AbstractIterableAssert<ConstraintViolationsAssert<T>, Iterable<? extends ConstraintViolation<T>>, ConstraintViolation<T>, ConstraintViolationAssert<T>> {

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
                                 .anyMatch(violation -> isAt(violation, path) && isOf(violation, constraint));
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

  /// Verifies that the constraint violations contain a violation at the given property path, whatever the constraint.
  ///
  /// @param path the path.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `path` is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is no violation at the given path.
  public ConstraintViolationsAssert<T> hasViolation(String path) {
    requireNonNull(path, "The path to look for should not be null");
    isNotNull();
    if (StreamSupport.stream(actual.spliterator(), false).noneMatch(violation -> isAt(violation, path))) {
      throw assertionError(shouldHaveViolationAt(actual, path));
    }
    return myself;
  }

  /// Verifies that the constraint violations do not contain a violation of the given constraint at the given property path.
  ///
  /// @param path the path.
  /// @param constraint the constraint.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `path` is `null`.
  /// @throws NullPointerException if `constraint` is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the constraint is violated at the given path.
  public ConstraintViolationsAssert<T> doesNotHaveViolation(String path, Class<? extends Annotation> constraint) {
    requireNonNull(path, "The path to look for should not be null");
    requireNonNull(constraint, "The constraint to look for should not be null");
    isNotNull();
    if (StreamSupport.stream(actual.spliterator(), false)
                     .anyMatch(violation -> isAt(violation, path) && isOf(violation, constraint))) {
      throw assertionError(shouldNotHaveConstraintViolation(actual, path, constraint));
    }
    return myself;
  }

  /// Verifies that the constraint violations contain a violation with the given interpolated message at the given property path.
  ///
  /// @param path the path.
  /// @param message the message.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `path` is `null`.
  /// @throws NullPointerException if `message` is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if there is no such violation.
  public ConstraintViolationsAssert<T> hasViolationWithMessage(String path, String message) {
    requireNonNull(path, "The path to look for should not be null");
    requireNonNull(message, "The message to look for should not be null");
    isNotNull();
    if (StreamSupport.stream(actual.spliterator(), false)
                     .noneMatch(violation -> isAt(violation, path) && message.equals(violation.getMessage()))) {
      throw assertionError(shouldHaveViolationWithMessage(actual, path, message));
    }
    return myself;
  }

  /// Verifies that the constraint violations are at exactly the given property paths, in any order and however many there are at
  /// each path.
  ///
  /// @param paths the paths.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `paths` is `null`.
  /// @throws AssertionError if the actual constraint violations are `null`.
  /// @throws AssertionError if the violated paths differ from the given ones.
  public ConstraintViolationsAssert<T> hasViolationsExactlyAt(String... paths) {
    requireNonNull(paths, "The paths to look for should not be null");
    isNotNull();
    Set<String> expected = new LinkedHashSet<>(List.of(paths));
    Set<String> found = StreamSupport.stream(actual.spliterator(), false).map(violation -> violation.getPropertyPath().toString())
                                     .collect(Collectors.toCollection(LinkedHashSet::new));
    if (!found.equals(expected)) {
      throw assertionError(shouldHaveViolationsExactlyAt(actual, expected, found));
    }
    return myself;
  }

  /// Navigates to the only violation at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = validator.validate(new User("Ada", "not an email"));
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
    requireNonNull(path, "The path to look for should not be null");
    isNotNull();
    List<ConstraintViolation<T>> found = StreamSupport.stream(actual.spliterator(), false)
                                                      .filter(violation -> isAt(violation, path))
                                                      .collect(Collectors.toList());
    if (found.isEmpty()) {
      throw assertionError(shouldHaveViolationAt(actual, path));
    }
    if (found.size() > 1) {
      throw assertionError(shouldHaveSingleViolation(actual, path, found));
    }
    return withStateOf(info, new ConstraintViolationAssert<>(found.get(0)));
  }

  /// Navigates to the only violation of the given constraint at the given property path.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = validator.validate(new User("Ada", "not an email"));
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
    requireNonNull(path, "The path to look for should not be null");
    requireNonNull(constraint, "The constraint to look for should not be null");
    isNotNull();
    List<ConstraintViolation<T>> found = StreamSupport.stream(actual.spliterator(), false)
                                                      .filter(violation -> isAt(violation, path) && isOf(violation, constraint))
                                                      .collect(Collectors.toList());
    if (found.isEmpty()) {
      throw assertionError(shouldHaveViolation(actual, path, constraint));
    }
    if (found.size() > 1) {
      throw assertionError(shouldHaveSingleViolation(actual, path, constraint, found));
    }
    return withStateOf(info, new ConstraintViolationAssert<>(found.get(0)));
  }

  @Override
  protected ConstraintViolationAssert<T> toAssert(ConstraintViolation<T> value, String description) {
    return new ConstraintViolationAssert<>(value).as(description);
  }

  @Override
  protected ConstraintViolationsAssert<T> newAbstractIterableAssert(Iterable<? extends ConstraintViolation<T>> iterable) {
    return new ConstraintViolationsAssert<>(iterable);
  }

  private boolean isAt(ConstraintViolation<T> violation, String path) {
    return violation.getPropertyPath().toString().equals(path);
  }

  private boolean isOf(ConstraintViolation<T> violation, Class<? extends Annotation> constraint) {
    return violation.getConstraintDescriptor().getAnnotation().annotationType() == constraint;
  }

}
