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
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonString.shouldBeJsonString;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonValue;

@SuppressWarnings("deprecation") // the deprecated overloads are still tested
class JsonValueAssert_isString_Test {

  @Test
  void should_fail_if_actual_is_null_without_expected_value() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isString());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_is_not_a_string_without_expected_value() {
    // GIVEN
    JsonValue actual = Json.createValue(36);
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isString());
    // THEN
    then(assertionError).hasMessage(shouldBeJsonString(actual).create());
  }

  @Test
  void should_pass_if_actual_is_a_string() {
    // GIVEN
    JsonValue actual = Json.createValue("Ada");
    // WHEN/THEN
    assertThat(actual).isString();
  }

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isString("Ada"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_is_another_string() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(Json.createValue("Ada")).isString("Bob"));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonString(Json.createValue("Ada"), "Bob").create());
  }

  @Test
  void should_fail_if_actual_is_not_a_string() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isString("Ada"));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonString(actual, "Ada").create());
  }

  @Test
  void should_fail_if_expected_is_null() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).isString(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected string should not be null");
  }

  @Test
  void should_pass_if_actual_is_the_string() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN/THEN
    assertThat(actual).at("/name").isString("Ada");
  }

}
