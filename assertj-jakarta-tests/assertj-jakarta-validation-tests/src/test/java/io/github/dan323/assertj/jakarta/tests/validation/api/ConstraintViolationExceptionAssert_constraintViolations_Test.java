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
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.Set;

import org.assertj.core.presentation.HexadecimalRepresentation;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;

class ConstraintViolationExceptionAssert_constraintViolations_Test {

  record User(@Email String email) {
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    ConstraintViolationException actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).constraintViolations());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_keeping_the_description() {
    // GIVEN
    var actual = new ConstraintViolationException(Validation.buildDefaultValidatorFactory().getValidator()
                                                            .validate(new User("nope")));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("request").constraintViolations().isEmpty());
    // THEN
    then(assertionError).hasMessageContaining("[request]");
  }

  @Test
  void should_pass_with_violation_assertions() {
    // GIVEN
    var actual = new ConstraintViolationException(Validation.buildDefaultValidatorFactory().getValidator()
                                                            .validate(new User("nope")));
    // WHEN/THEN
    assertThat(actual).hasMessageContaining("email").constraintViolations().hasViolation("email", Email.class);
  }

  @Test
  void should_keep_the_description_as_is() {
    // GIVEN
    var actual = new ConstraintViolationException(Set.of());
    // WHEN
    var result = assertThat(actual).as("state %s", "%n").constraintViolations();
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state %n");
  }

  @Test
  void should_keep_the_representation() {
    // GIVEN
    var actual = new ConstraintViolationException(Set.of());
    var representation = new HexadecimalRepresentation();
    // WHEN
    var result = assertThat(actual).withRepresentation(representation).constraintViolations();
    // THEN
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
  }

  @Test
  void should_keep_the_overriding_error_message() {
    // GIVEN
    var actual = new ConstraintViolationException(Set.of());
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom").constraintViolations()
                                                                      .hasSize(9));
    // THEN
    then(assertionError).hasMessage("custom");
  }

}
