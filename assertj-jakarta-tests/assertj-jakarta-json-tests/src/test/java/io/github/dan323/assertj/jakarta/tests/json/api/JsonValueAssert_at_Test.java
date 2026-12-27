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
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonStructure.shouldBeJsonStructure;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueAt.shouldHaveValueAt;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.assertj.core.presentation.HexadecimalRepresentation;
import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonValue;

class JsonValueAssert_at_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).at("/name"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_pointer_references_nothing() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).at("/missing"));
    // THEN
    then(assertionError).hasMessage(shouldHaveValueAt(actual, "/missing").create());
  }

  @Test
  void should_fail_if_actual_is_not_a_structure() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(Json.createValue("Ada")).at("/name"));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonStructure(Json.createValue("Ada")).create());
  }

  @Test
  void should_fail_if_pointer_is_null() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).at(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The JSON Pointer should not be null");
  }

  @Test
  void should_pass_if_pointer_references_a_value() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN/THEN
    assertThat(actual).at("/name");
  }

  @Test
  void should_fail_if_an_intermediate_node_is_missing() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).at("/a/b"));
    // THEN
    then(assertionError).hasMessage(shouldHaveValueAt(actual, "/a/b").create());
  }

  @Test
  void should_keep_the_description_as_is() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    // WHEN
    var result = assertThat(actual).as("state %s", "%n").at("/a");
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state %n");
  }

  @Test
  void should_keep_the_representation() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    var representation = new HexadecimalRepresentation();
    // WHEN
    var result = assertThat(actual).withRepresentation(representation).at("/a");
    // THEN
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
  }

  @Test
  void should_keep_the_overriding_error_message() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("a", 1).build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom").at("/a").asString()
                                                                      .isEqualTo("x"));
    // THEN
    then(assertionError).hasMessage("custom");
  }

}
