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

import static io.github.dan323.assertj.jakarta.validation.api.InstanceOfAssertFactories.CONSTRAINT_VIOLATION_EXCEPTION;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.BDDAssertions.then;

import java.util.Set;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.validation.api.ConstraintViolationExceptionAssert;
import jakarta.validation.ConstraintViolationException;

class InstanceOfAssertFactories_constraintViolationException_Test {

  @Test
  void should_create_the_assertion() {
    // GIVEN
    Throwable actual = new ConstraintViolationException(Set.of());
    // WHEN
    var result = assertThat(actual).asInstanceOf(CONSTRAINT_VIOLATION_EXCEPTION);
    // THEN
    then(result).isInstanceOf(ConstraintViolationExceptionAssert.class);
  }

}
