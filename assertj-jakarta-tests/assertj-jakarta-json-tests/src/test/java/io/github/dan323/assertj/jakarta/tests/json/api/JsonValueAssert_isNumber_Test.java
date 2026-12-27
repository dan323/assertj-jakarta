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
package io.github.dan323.assertj.jakarta.tests.json.api;

import static io.github.dan323.assertj.jakarta.json.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonNumber.shouldBeJsonNumber;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonValue;

@SuppressWarnings("deprecation") // the deprecated overloads are still tested
class JsonValueAssert_isNumber_Test {

  @Test
  void should_fail_if_actual_is_null_without_expected_value() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_is_not_a_number_without_expected_value() {
    // GIVEN
    JsonValue actual = Json.createValue("36");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber());
    // THEN
    then(assertionError).hasMessage(shouldBeJsonNumber(actual).create());
  }

  @Test
  void should_pass_if_actual_is_a_number() {
    // GIVEN
    JsonValue actual = Json.createValue(36);
    // WHEN/THEN
    assertThat(actual).isNumber();
  }

  @Test
  void should_fail_if_actual_is_null_with_long() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber(36));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_with_long_if_expectation_is_not_met() {
    // GIVEN
    JsonValue actual = Json.createValue(36);
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber(7));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonNumber(actual, BigDecimal.valueOf(7)).create());
  }

  @Test
  void should_pass_with_long_if_expectation_is_met() {
    // GIVEN
    JsonValue actual = Json.createValue(36);
    // WHEN/THEN
    assertThat(actual).isNumber(36);
  }

  @Test
  void should_fail_if_actual_is_null_with_BigDecimal() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber(BigDecimal.ONE));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_with_BigDecimal_if_expectation_is_not_met() {
    // GIVEN
    JsonValue actual = Json.createValue(new BigDecimal("1.0"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isNumber(BigDecimal.TEN));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonNumber(actual, BigDecimal.TEN).create());
  }

  @Test
  void should_pass_with_BigDecimal_if_expectation_is_met() {
    // GIVEN
    JsonValue actual = Json.createValue(new BigDecimal("1.0"));
    // WHEN/THEN
    assertThat(actual).isNumber(BigDecimal.ONE);
  }

  @Test
  void should_fail_if_expected_is_null_with_BigDecimal() {
    // GIVEN
    JsonValue actual = Json.createValue(new BigDecimal("1.0"));
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).isNumber((BigDecimal) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected number should not be null");
  }

}
