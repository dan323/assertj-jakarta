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

import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;

import java.io.StringReader;
import java.util.List;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.json.api.JsonSoftAssertions;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

class JsonSoftAssertions_assertThat_Test {

  private static final JsonObject USER = Json.createReader(new StringReader(
                                                                            "{\"name\":\"Ada\",\"age\":36,\"tags\":[\"a\"],\"address\":{}}"))
                                             .readObject();

  @Test
  void should_collect_the_failures_after_navigating() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/name").isString("Bob").isTrue();
    softly.assertThat(USER).at("/age").isNumber(40);
    softly.assertThat((JsonValue) USER).at("/tags").asJsonArray().at("/0").isString("b");
    softly.assertThat(USER).at("/tags").asJsonArray().hasValueType(JsonValue.ValueType.OBJECT).at("/0").isTrue();
    softly.assertThat(USER).at("/address").asJsonObject().containsKey("street").hasValueType(JsonValue.ValueType.ARRAY);
    softly.assertThat(USER).at("/name").asString().isEqualTo("Bob").startsWith("B");
    softly.assertThat(USER).at("/age").asNumber().isZero().isNegative();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(12);
  }

  @Test
  void should_report_one_failure_for_a_missing_pointer_on_a_value() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat((JsonValue) USER).at("/missing").isString("a").at("/b").asString().isEqualTo("c");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_missing_pointer_on_an_object() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/missing").asJsonObject().containsKey("a").at("/b").isTrue();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_missing_pointer_on_an_array() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER.getJsonArray("tags")).at("/7").asJsonArray().hasSize(2).at("/0").isTrue();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_value_which_is_not_a_string() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/age").asString().isEqualTo("36").startsWith("3");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_value_which_is_not_a_number() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/name").asNumber().isZero().isPositive();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_value_which_is_not_an_object() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/name").asJsonObject().containsKey("a").hasSize(3);
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_value_which_is_not_an_array() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).at("/name").asJsonArray().hasSize(3).isNotEmpty();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_collect_the_failures_of_list_elements() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    var array = Json.createArrayBuilder(List.of("a", "b")).build();
    // WHEN
    softly.assertThat(array).first().isString("x").isTrue();
    softly.assertThat(array).filteredOn(value -> true).hasSize(3).at("/0").isTrue();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(4);
  }

  @Test
  void should_keep_the_assertions_of_core() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat("Ada").isEqualTo("Bob");
    softly.assertThat(1).isZero();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(2);
  }

  @Test
  void should_keep_the_description_after_navigating() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    // WHEN
    softly.assertThat(USER).as("user").at("/name").isString("Bob");
    softly.assertThat(USER).as("user").at("/missing");
    // THEN
    then(softly.assertionErrorsCollected()).allSatisfy(error -> then(error).hasMessageStartingWith("[user]"));
  }

  @Test
  void should_fail_at_once_without_soft_assertions() {
    // GIVEN
    var actual = io.github.dan323.assertj.jakarta.json.api.Assertions.assertThat(USER);
    // WHEN
    var assertionError = expectAssertionError(() -> actual.at("/missing"));
    // THEN
    then(assertionError).hasMessageContaining("/missing");
  }

  @Test
  void should_collect_the_failures_of_methods_building_an_array_of_elements() {
    // GIVEN
    var softly = new JsonSoftAssertions();
    var array = Json.createArrayBuilder(List.of("a")).build();
    var others = List.<JsonValue> of(JsonValue.TRUE);
    // WHEN
    softly.assertThat(array).containsExactlyElementsOf(others);
    softly.assertThat(array).containsExactlyInAnyOrderElementsOf(others);
    softly.assertThat(array).containsOnlyElementsOf(others);
    softly.assertThat(array).hasSameElementsAs(others);
    softly.assertThat(array).containsOnlyOnceElementsOf(others);
    softly.assertThat(array).containsAnyElementsOf(others);
    softly.assertThat(USER).containsKey("missing");
    softly.assertThat(USER).doesNotContainKey("name");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(8);
  }
}
