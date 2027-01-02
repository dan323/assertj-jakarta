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

import static io.github.dan323.assertj.jakarta.validation.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.data.Index.atIndex;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.validation.api.ConstraintViolationListAssert;
import io.github.dan323.assertj.jakarta.validation.api.ConstraintViolationsAssert;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class Assertions_assertThat_Test {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  private static Set<ConstraintViolation<User>> violations() {
    return Validation.buildDefaultValidatorFactory().getValidator().validate(new User("", "nope"));
  }

  @Test
  void should_create_violations_assertions_for_a_set() {
    // WHEN
    ConstraintViolationsAssert<User> result = assertThat(violations());
    // THEN
    then((Object) result).isExactlyInstanceOf(ConstraintViolationsAssert.class);
  }

  @Test
  void should_create_violations_assertions_for_another_collection() {
    // WHEN
    ConstraintViolationsAssert<User> result = assertThat(new ArrayDeque<>(violations()));
    // THEN
    result.hasViolationsExactlyAt("name", "email");
  }

  @Test
  void should_keep_the_list_assertions_for_a_list() {
    // GIVEN
    Comparator<ConstraintViolation<User>> byPath = Comparator.comparing(violation -> violation.getPropertyPath().toString());
    List<ConstraintViolation<User>> violations = new ArrayList<>(violations());
    violations.sort(byPath);
    // WHEN
    ConstraintViolationListAssert<User> result = assertThat(violations);
    // THEN
    result.hasSize(2)
          .isSortedAccordingTo(byPath)
          .hasViolation("name")
          .contains(violations.get(0), atIndex(0))
          .filteredOn(violation -> violation.getPropertyPath().toString().equals("name"))
          .hasViolationsExactlyAt("name");
  }

  @Test
  void should_give_violation_assertions_for_the_elements_of_a_list() {
    // GIVEN
    List<ConstraintViolation<User>> violations = new ArrayList<>(violations());
    // WHEN/THEN
    assertThat(violations).filteredOn(violation -> violation.getPropertyPath().toString().equals("email"))
                          .singleElement()
                          .hasInvalidValue("nope");
  }

  @Test
  void should_leave_lists_of_other_types_to_assertj() {
    // GIVEN
    List<String> names = List.of("Ada");
    // WHEN/THEN
    assertThat(names).contains("Ada", atIndex(0));
  }

}
