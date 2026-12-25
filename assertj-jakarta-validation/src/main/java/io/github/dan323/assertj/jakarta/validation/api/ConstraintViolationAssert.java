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

import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveConstraint.shouldHaveConstraint;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveInvalidValue.shouldHaveInvalidValue;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveMessage.shouldHaveMessage;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveMessageTemplate.shouldHaveMessageTemplate;
import static java.util.Objects.requireNonNull;

import java.lang.annotation.Annotation;
import java.util.Objects;

import org.assertj.core.api.AbstractObjectAssert;

import jakarta.validation.ConstraintViolation;

/// Assertions for a single [ConstraintViolation], including all the assertions available for an [Object].
///
/// To create an instance of this class, invoke [Assertions#assertThat(ConstraintViolation)] or
/// [ConstraintViolationsAssert#violation(String)].
///
/// @param <T> the type of the validated bean
/// @author dan323
public class ConstraintViolationAssert<T> extends AbstractObjectAssert<ConstraintViolationAssert<T>, ConstraintViolation<T>> {

  /// Creates a new assertion for the given constraint violation.
  ///
  /// @param actual the actual value
  protected ConstraintViolationAssert(final ConstraintViolation<T> actual) {
    super(actual, ConstraintViolationAssert.class);
  }

  /// Verifies that the actual [ConstraintViolation] has the given interpolated message, which may depend on the locale.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = validator.validate(new User("Ada", "not an email"));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).violation("email").hasMessage("not a valid email");
  ///
  /// // this assertion fails
  /// assertThat(violations).violation("email").hasMessage("other");
  /// ```
  ///
  /// @param message the interpolated message.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the message is `null`.
  /// @throws AssertionError if the actual [ConstraintViolation] is `null`.
  /// @throws AssertionError if the actual message is different.
  public ConstraintViolationAssert<T> hasMessage(String message) {
    requireNonNull(message, "The message to look for should not be null");
    isNotNull();
    if (!message.equals(actual.getMessage())) {
      throw assertionError(shouldHaveMessage(actual, message, actual.getMessage()));
    }
    return myself;
  }

  /// Verifies that the actual [ConstraintViolation] has the given message template, which does not depend on the locale.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = validator.validate(new User("Ada", "not an email"));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).violation("email").hasMessageTemplate("not a valid email");
  ///
  /// // this assertion fails
  /// assertThat(violations).violation("email").hasMessageTemplate("{jakarta.validation.constraints.Email.message}");
  /// ```
  ///
  /// @param template the message template, such as `{jakarta.validation.constraints.Email.message}`.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the template is `null`.
  /// @throws AssertionError if the actual [ConstraintViolation] is `null`.
  /// @throws AssertionError if the actual message template is different.
  public ConstraintViolationAssert<T> hasMessageTemplate(String template) {
    requireNonNull(template, "The message template to look for should not be null");
    isNotNull();
    if (!template.equals(actual.getMessageTemplate())) {
      throw assertionError(shouldHaveMessageTemplate(actual, template, actual.getMessageTemplate()));
    }
    return myself;
  }

  /// Verifies that the actual [ConstraintViolation] has the given invalid value. Arrays are compared by their content.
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
  /// assertThat(violations).violation("email").hasInvalidValue("ada@example.org");
  /// ```
  ///
  /// @param invalidValue the value which failed the validation, possibly `null`.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [ConstraintViolation] is `null`.
  /// @throws AssertionError if the actual invalid value is different.
  public ConstraintViolationAssert<T> hasInvalidValue(Object invalidValue) {
    isNotNull();
    if (!Objects.deepEquals(actual.getInvalidValue(), invalidValue)) {
      throw assertionError(shouldHaveInvalidValue(actual, invalidValue, actual.getInvalidValue()));
    }
    return myself;
  }

  /// Verifies that the actual [ConstraintViolation] is a violation of the given constraint.
  ///
  /// Example:
  ///
  /// ```java
  /// var violations = validator.validate(new User("Ada", "not an email"));
  ///
  /// // this assertion succeeds
  /// assertThat(violations).violation("email").hasConstraint(Email.class);
  ///
  /// // this assertion fails
  /// assertThat(violations).violation("email").hasConstraint(NotBlank.class);
  /// ```
  ///
  /// @param constraint the constraint annotation type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the constraint is `null`.
  /// @throws AssertionError if the actual [ConstraintViolation] is `null`.
  /// @throws AssertionError if the violated constraint is another one.
  public ConstraintViolationAssert<T> hasConstraint(Class<? extends Annotation> constraint) {
    requireNonNull(constraint, "The constraint to look for should not be null");
    isNotNull();
    Class<? extends Annotation> found = actual.getConstraintDescriptor().getAnnotation().annotationType();
    if (found != constraint) {
      throw assertionError(shouldHaveConstraint(actual, constraint, found));
    }
    return myself;
  }

}
