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
import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.validation.api.ValidationSoftAssertions;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ValidationSoftAssertions_assertSoftly_Test {

  record User(@NotBlank String name, @Email String email) {
  }

  @Test
  void should_report_all_the_failures_together() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("", "nope"));
    // WHEN
    var assertionError = expectAssertionError(() -> ValidationSoftAssertions.assertSoftly(softly -> {
      softly.assertThat(violations).violation("name").hasMessage("x");
      softly.assertThat(new ConstraintViolationException(violations)).constraintViolations().hasViolation("missing");
    }));
    // THEN
    then(assertionError).hasMessageContaining("2 failures");
  }

}
