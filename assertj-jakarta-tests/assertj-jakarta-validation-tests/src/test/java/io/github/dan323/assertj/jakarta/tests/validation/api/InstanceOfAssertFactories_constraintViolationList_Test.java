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

import static io.github.dan323.assertj.jakarta.validation.api.InstanceOfAssertFactories.CONSTRAINT_VIOLATION_LIST;
import static io.github.dan323.assertj.jakarta.validation.api.InstanceOfAssertFactories.constraintViolationList;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.data.Index.atIndex;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import jakarta.validation.Validation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

class InstanceOfAssertFactories_constraintViolationList_Test {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  @Test
  void should_offer_violation_assertions() {
    // GIVEN
    Object actual = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    // WHEN/THEN
    assertThat(actual).asInstanceOf(CONSTRAINT_VIOLATION_LIST).hasViolation("email", Email.class);
  }

  @Test
  void should_offer_violation_assertions_of_the_bean_type() {
    // GIVEN
    var violations = new ArrayList<>(Validation.buildDefaultValidatorFactory().getValidator().validate(new User("Ada", "nope")));
    Object actual = violations;
    // WHEN/THEN
    assertThat(actual).asInstanceOf(constraintViolationList(User.class))
                      .contains(violations.get(0), atIndex(0))
                      .hasViolation("email");
  }

}
