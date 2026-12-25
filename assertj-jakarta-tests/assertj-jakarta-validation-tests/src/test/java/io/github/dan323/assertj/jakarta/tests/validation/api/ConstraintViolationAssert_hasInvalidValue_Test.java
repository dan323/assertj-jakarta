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
import static io.github.dan323.assertj.jakarta.validation.error.ShouldHaveInvalidValue.shouldHaveInvalidValue;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

class ConstraintViolationAssert_hasInvalidValue_Test {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    ConstraintViolation<User> actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasInvalidValue("nope"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_expectation_is_not_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    var actual = violations.iterator().next();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasInvalidValue("other"));
    // THEN
    then(assertionError).hasMessage(shouldHaveInvalidValue(actual, "other", "nope").create());
  }

  @Test
  void should_pass_if_expectation_is_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    var actual = violations.iterator().next();
    // WHEN/THEN
    assertThat(actual).hasInvalidValue("nope");
  }

  @Test
  void should_compare_arrays_by_content() {
    // GIVEN
    record Tags(@Size(min = 2) String[] values) {
    }
    var actual = Validation.buildDefaultValidatorFactory().getValidator().validate(new Tags(new String[] { "a" })).iterator()
                           .next();
    // WHEN/THEN
    assertThat(actual).hasInvalidValue(new String[] { "a" });
  }

}
