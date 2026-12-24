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
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonValue;

class JsonArrayAssert_hasValueType_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonArray actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasValueType(JsonValue.ValueType.ARRAY));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_the_assertion_does_not_hold() {
    // GIVEN
    JsonArray actual = Json.createArrayBuilder().add("Ada").add("Grace").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("my json").hasValueType(JsonValue.ValueType.STRING));
    // THEN
    then(assertionError).hasMessageContaining("[my json]");
  }

  @Test
  void should_pass_if_the_assertion_holds() {
    // GIVEN
    JsonArray actual = Json.createArrayBuilder().add("Ada").add("Grace").build();
    // WHEN/THEN
    assertThat(actual).hasValueType(JsonValue.ValueType.ARRAY);
  }

}
