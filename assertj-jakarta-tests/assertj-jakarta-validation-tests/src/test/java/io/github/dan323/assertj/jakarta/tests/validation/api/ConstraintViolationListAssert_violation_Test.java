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
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolation.shouldHaveViolation;
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveViolationAt.shouldHaveViolationAt;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ConstraintViolationListAssert_violation_Test {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    List<ConstraintViolation<User>> violations = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).violation("name"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_violation_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).violation("name"));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolationAt(violations, "name").create());
  }

  @Test
  void should_pass_if_there_is_a_violation_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN/THEN
    assertThat(violations).violation("email").hasInvalidValue("nope");
  }

  @Test
  void should_fail_if_the_constraint_is_not_violated_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).violation("email", NotBlank.class));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolation(violations, "email", NotBlank.class).create());
  }

  @Test
  void should_pass_if_the_constraint_is_violated_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN/THEN
    assertThat(violations).violation("email", Email.class).hasInvalidValue("nope");
  }

  @Test
  void should_keep_the_description() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN
    var result = assertThat(violations).as("state %s", "%n").violation("email");
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state %n");
  }

}
