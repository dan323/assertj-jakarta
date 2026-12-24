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
package io.github.dan323.assertj.jakarta.tests.validation.api;

import static io.github.dan323.assertj.jakarta.tests.validation.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.validation.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldNotHaveConstraintViolation.shouldNotHaveConstraintViolation;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.Set;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ConstraintViolationsAssert_doesNotHaveViolation_Test {

  record User(@NotBlank String name, @Email String email) {
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Set<ConstraintViolation<User>> violations = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).doesNotHaveViolation("email", NotBlank.class));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_expectation_is_not_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).doesNotHaveViolation("email", Email.class));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveConstraintViolation(violations, "email", Email.class).create());
  }

  @Test
  void should_pass_if_expectation_is_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN/THEN
    assertThat(violations).doesNotHaveViolation("email", NotBlank.class);
  }

  @Test
  void should_fail_if_path_is_null() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(violations).doesNotHaveViolation((String) null, NotBlank.class));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The path to look for should not be null");
  }

  @Test
  void should_fail_if_constraint_is_null() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(violations).doesNotHaveViolation("email", (Class<Email>) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The constraint to look for should not be null");
  }

}
