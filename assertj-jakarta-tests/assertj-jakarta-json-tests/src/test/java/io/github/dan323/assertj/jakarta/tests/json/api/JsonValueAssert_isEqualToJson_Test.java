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
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeEqualToJson.shouldBeEqualToJson;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonException;
import jakarta.json.JsonValue;

class JsonValueAssert_isEqualToJson_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isEqualToJson("[ 1, 2 ]"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_expectation_is_not_met() {
    // GIVEN
    JsonValue actual = Json.createArrayBuilder().add(1).add(2).build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).isEqualToJson("[2, 1]"));
    // THEN
    then(assertionError).hasMessage(shouldBeEqualToJson(actual, Json.createArrayBuilder().add(2).add(1).build()).create());
  }

  @Test
  void should_pass_if_expectation_is_met() {
    // GIVEN
    JsonValue actual = Json.createArrayBuilder().add(1).add(2).build();
    // WHEN/THEN
    assertThat(actual).isEqualToJson("[ 1, 2 ]");
  }

  @Test
  void should_fail_if_expected_is_null() {
    // GIVEN
    JsonValue actual = Json.createArrayBuilder().add(1).add(2).build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).isEqualToJson((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected JSON should not be null");
  }

  @Test
  void should_fail_if_expected_has_a_second_value() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).isEqualToJson("{} {}"));
    // THEN
    then(thrown).isInstanceOf(JsonException.class);
  }

  @Test
  void should_fail_if_expected_has_trailing_content() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).isEqualToJson("{} garbage"));
    // THEN
    then(thrown).isInstanceOf(JsonException.class);
  }

  @Test
  void should_pass_if_expected_is_followed_by_whitespace() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().build();
    // WHEN/THEN
    assertThat(actual).isEqualToJson("{} \n");
  }

}
