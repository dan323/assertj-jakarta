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
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Valid;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class ConstraintViolationsAssert_hasViolation_Test {

  record User(@NotBlank String name, @Email String email) {
  }

  record Inner(@NotBlank String x) {
  }

  record Containers(List<@NotBlank String> tags, Map<String, @NotBlank String> map, List<@Valid Inner> inners) {
  }

  record Sets(Set<@NotBlank String> labels, Set<@Valid Inner> inners) {
  }

  static class Greeter {

    void greet(@NotBlank String name) {
      // only its constraints matter
    }
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Set<ConstraintViolation<User>> violations = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("email", Email.class));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_path_has_no_violation() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("name", Email.class));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolation(violations, "name", Email.class).create());
  }

  @Test
  void should_fail_if_another_constraint_is_violated() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("email", NotBlank.class));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolation(violations, "email", NotBlank.class).create());
  }

  @Test
  void should_fail_if_path_is_null() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(violations).hasViolation(null, Email.class));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The path to look for should not be null");
  }

  @Test
  void should_fail_if_constraint_is_null() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(violations).hasViolation("email", null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The constraint to look for should not be null");
  }

  @Test
  void should_pass_if_constraint_is_violated_at_path() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN/THEN
    assertThat(violations).hasViolation("email", Email.class);
  }

  @Test
  void should_fail_if_actual_is_null_with_String() {
    // GIVEN
    Set<ConstraintViolation<User>> violations = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("email"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_with_String_if_expectation_is_not_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("name"));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolationAt(violations, "name").create());
  }

  @Test
  void should_pass_with_String_if_expectation_is_met() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN/THEN
    assertThat(violations).hasViolation("email");
  }

  @Test
  void should_fail_if_path_is_null_with_String() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(violations).hasViolation((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The path to look for should not be null");
  }

  @Test
  void should_pass_with_the_path_of_a_list_element() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Containers(List.of(""), Map.of(), List.of()));
    // WHEN/THEN
    assertThat(violations).hasViolation("tags[0].<list element>");
  }

  @Test
  void should_fail_if_the_path_of_a_list_element_is_incomplete() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Containers(List.of(""), Map.of(), List.of()));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(violations).hasViolation("tags[0]"));
    // THEN
    then(assertionError).hasMessage(shouldHaveViolationAt(violations, "tags[0]").create());
  }

  @Test
  void should_pass_with_the_path_of_a_map_value() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Containers(List.of(), Map.of("k", ""), List.of()));
    // WHEN/THEN
    assertThat(violations).hasViolation("map[k].<map value>");
  }

  @Test
  void should_pass_with_the_path_of_a_nested_bean_in_a_list() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Containers(List.of(), Map.of(), List.of(new Inner(""))));
    // WHEN/THEN
    assertThat(violations).hasViolation("inners[0].x");
  }

  @Test
  void should_pass_with_the_path_of_a_set_element() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Sets(Set.of(""), Set.of()));
    // WHEN/THEN
    assertThat(violations).hasViolation("labels[].<iterable element>");
  }

  @Test
  void should_pass_with_the_path_of_a_nested_bean_in_a_set() {
    // GIVEN
    var violations = Validation.buildDefaultValidatorFactory().getValidator()
                               .validate(new Sets(Set.of(), Set.of(new Inner(""))));
    // WHEN/THEN
    assertThat(violations).hasViolation("inners[].x");
  }

  @Test
  void should_pass_with_the_path_of_a_method_parameter() throws NoSuchMethodException {
    // GIVEN
    var method = Greeter.class.getDeclaredMethod("greet", String.class);
    var violations = Validation.buildDefaultValidatorFactory().getValidator().forExecutables()
                               .validateParameters(new Greeter(), method, new Object[] { "" });
    // The parameter is only named if the class is compiled with -parameters
    var parameter = method.getParameters()[0].getName();
    // WHEN/THEN
    assertThat(violations).hasViolation("greet." + parameter);
  }

}
