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
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractIterableAssert;

import jakarta.validation.ConstraintViolation;

/// Assertions for a group of [ConstraintViolation]s.
///
/// To create an instance of this class, invoke [Assertions#assertThat(java.util.Set)].
///
/// @param <T> the type of the validated bean
/// @author dan323
public class ConstraintViolationsAssert<T> extends
    AbstractIterableAssert<ConstraintViolationsAssert<T>, Iterable<? extends ConstraintViolation<T>>, ConstraintViolation<T>, ConstraintViolationAssert<T>> {

  /// Creates a new assertion for the given constraint violations.
  ///
  /// @param actual the actual value
  public ConstraintViolationsAssert(final Iterable<? extends ConstraintViolation<T>> actual) {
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
  public final ConstraintViolationAssert<T> violation(String path) {
    requireNonNull(path, "The path to look for should not be null");
    return navigate(() -> {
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
    }, () -> new ConstraintViolationAssert<>(null));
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
  public final ConstraintViolationAssert<T> violation(String path, Class<? extends Annotation> constraint) {
    requireNonNull(path, "The path to look for should not be null");
    requireNonNull(constraint, "The constraint to look for should not be null");
    return navigate(() -> {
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
    }, () -> new ConstraintViolationAssert<>(null));
  }

  @Override
  protected ConstraintViolationAssert<T> toAssert(ConstraintViolation<T> value, String description) {
    return getForProxy(new ConstraintViolationAssert<>(value)).as(description);
  }

  @Override
  protected ConstraintViolationsAssert<T> newAbstractIterableAssert(Iterable<? extends ConstraintViolation<T>> iterable) {
    return new ConstraintViolationsAssert<>(iterable);
  }

  // assertj-core passes these on in arrays of Object, which soft assertions cannot cast to the element type
  @Override
  public ConstraintViolationsAssert<T> containsExactlyElementsOf(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsExactly(toTypedArray(iterable));
  }

  @Override
  public ConstraintViolationsAssert<T> containsExactlyInAnyOrderElementsOf(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsExactlyInAnyOrder(toTypedArray(iterable));
  }

  @Override
  public ConstraintViolationsAssert<T> containsOnlyElementsOf(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsOnly(toTypedArray(iterable));
  }

  @Override
  public ConstraintViolationsAssert<T> hasSameElementsAs(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsOnly(toTypedArray(iterable));
  }

  @Override
  public ConstraintViolationsAssert<T> containsOnlyOnceElementsOf(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsOnlyOnce(toTypedArray(iterable));
  }

  @Override
  public ConstraintViolationsAssert<T> containsAnyElementsOf(Iterable<? extends ConstraintViolation<T>> iterable) {
    return containsAnyOf(toTypedArray(iterable));
  }

  @SuppressWarnings("unchecked") // there are no arrays of generic types
  private ConstraintViolation<T>[] toTypedArray(Iterable<? extends ConstraintViolation<T>> iterable) {
    requireNonNull(iterable, "The iterable to compare actual with should not be null");
    var elements = new ArrayList<ConstraintViolation<T>>();
    iterable.forEach(elements::add);
    return elements.toArray((ConstraintViolation<T>[]) new ConstraintViolation<?>[0]);
  }

  private boolean isAt(ConstraintViolation<T> violation, String path) {
    return violation.getPropertyPath().toString().equals(path);
  }

  private boolean isOf(ConstraintViolation<T> violation, Class<? extends Annotation> constraint) {
    return violation.getConstraintDescriptor().getAnnotation().annotationType() == constraint;
  }

  /// Runs the checks of a navigation. Soft assertions intercept this method to collect their failure.
  ///
  /// @param check the checks and the navigation.
  protected void checkNavigation(Runnable check) {
    check.run();
  }

  /// Returns the assertions navigated to. Soft assertions intercept this method, named as `assertj-core` requires, to
  /// make them soft.
  ///
  /// @param <A> the type of the assertions
  /// @param assertion the assertions navigated to.
  /// @return the assertions.
  protected <A extends AbstractAssert<?, ?>> A getForProxy(A assertion) {
    return assertion;
  }

  private <A extends AbstractAssert<?, ?>> A navigate(Supplier<A> navigation, Supplier<A> deadEnd) {
    return SoftNavigation.navigate(this::checkNavigation, this::getForProxy, navigation, deadEnd);
  }

}
