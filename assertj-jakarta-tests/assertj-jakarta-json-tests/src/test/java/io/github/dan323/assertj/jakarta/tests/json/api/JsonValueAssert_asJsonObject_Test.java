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
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueType.shouldHaveValueType;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.assertj.core.presentation.HexadecimalRepresentation;
import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonValue;

class JsonValueAssert_asJsonObject_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).asJsonObject());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_another_type() {
    // GIVEN
    JsonValue actual = Json.createArrayBuilder().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).asJsonObject());
    // THEN
    then(assertionError).hasMessage(shouldHaveValueType(actual, JsonValue.ValueType.OBJECT).create());
  }

  @Test
  void should_pass_if_actual_is_a_json_object() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().build();
    // WHEN/THEN
    assertThat(actual).asJsonObject().isEmpty();
  }

  @Test
  void should_keep_the_description_as_is() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    // WHEN
    var result = assertThat(actual).as("state %s", "%n").asJsonObject();
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state %n");
  }

  @Test
  void should_keep_the_representation() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    var representation = new HexadecimalRepresentation();
    // WHEN
    var result = assertThat(actual).withRepresentation(representation).asJsonObject();
    // THEN
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
  }

  @Test
  void should_keep_the_overriding_error_message() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom").asJsonObject()
                                                                      .containsKey("b"));
    // THEN
    then(assertionError).hasMessage("custom");
  }

}
