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
import static io.github.dan323.assertj.jakarta.validation.error.ShouldNotHaveViolation.shouldNotHaveViolation;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ConstraintViolationListAssert_hasNoViolationsAt_Test {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    List<ConstraintViolation<User>> violations = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasNoViolationsAt("email"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_a_violation_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasNoViolationsAt("email"));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveViolation(violations, "email").create());
  }

  @Test
  void should_pass_if_there_is_no_violation_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN/THEN
    assertThat(violations).hasNoViolationsAt("name");
  }

  @Test
  void should_not_call_the_error_message_supplier_if_there_is_no_violation_at_the_path() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    var calls = new AtomicInteger();
    // WHEN
    assertThat(violations).withFailMessage(() -> "custom " + calls.incrementAndGet()).hasNoViolationsAt("name");
    // THEN
    then(calls).hasValue(0);
  }

  @Test
  void should_fail_with_the_message_of_the_error_message_supplier() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).withFailMessage(() -> "custom")
                                                                          .hasNoViolationsAt("email"));
    // THEN
    then(assertionError).hasMessage("custom");
  }

}
