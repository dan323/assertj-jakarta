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

import static org.assertj.core.api.BDDAssertions.then;

import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.validation.api.ValidationSoftAssertions;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ValidationSoftAssertions_assertThat_Test {

  record User(@NotBlank String name, @Email String email) {
  }

  private static final Set<ConstraintViolation<User>> VIOLATIONS = Validation.buildDefaultValidatorFactory().getValidator()
                                                                             .validate(new User("", "nope"));

  @Test
  void should_collect_the_failures_after_navigating() {
    // GIVEN
    var softly = new ValidationSoftAssertions();
    // WHEN
    softly.assertThat(VIOLATIONS).violation("name").hasMessage("x").hasMessageTemplate("y");
    softly.assertThat(VIOLATIONS).violation("name", NotBlank.class).hasMessage("x");
    softly.assertThat(VIOLATIONS).first().hasMessage("x");
    softly.assertThat(new ConstraintViolationException(VIOLATIONS)).constraintViolations().hasViolation("a").hasViolation("b");
    softly.assertThat(VIOLATIONS.iterator().next()).hasMessage("x");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(7);
  }

  @Test
  void should_report_one_failure_for_a_missing_violation() {
    // GIVEN
    var softly = new ValidationSoftAssertions();
    // WHEN
    softly.assertThat(VIOLATIONS).violation("missing").hasMessage("x").hasMessageTemplate("y");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_missing_violation_of_a_constraint() {
    // GIVEN
    var softly = new ValidationSoftAssertions();
    // WHEN
    softly.assertThat(VIOLATIONS).violation("name", Email.class).hasMessage("x").hasInvalidValue("y");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_null_exception() {
    // GIVEN
    var softly = new ValidationSoftAssertions();
    // WHEN
    softly.assertThat((ConstraintViolationException) null).constraintViolations().violation("name").hasMessage("x");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_collect_the_failures_of_methods_building_an_array_of_elements() {
    // GIVEN
    var softly = new ValidationSoftAssertions();
    var none = Set.<ConstraintViolation<User>> of();
    // WHEN
    softly.assertThat(VIOLATIONS).containsExactlyElementsOf(none);
    softly.assertThat(VIOLATIONS).containsExactlyInAnyOrderElementsOf(none);
    softly.assertThat(VIOLATIONS).containsOnlyElementsOf(none);
    softly.assertThat(VIOLATIONS).hasSameElementsAs(none);
    softly.assertThat(VIOLATIONS).containsOnlyOnceElementsOf(Set.of(VIOLATIONS.iterator().next()))
          .containsExactlyElementsOf(VIOLATIONS);
    softly.assertThat(VIOLATIONS).containsAnyElementsOf(Set.of(VIOLATIONS.iterator().next())).isEmpty();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(5);
  }
}
