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

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonArray;

class JsonArrayAssert_first_Test {

  @Test
  void should_pass_with_json_value_assertions_on_the_element() {
    // GIVEN
    JsonArray actual = Json.createArrayBuilder().add("Ada").add("Grace").build();
    // WHEN/THEN
    assertThat(actual).hasSize(2).first().asString().isEqualTo("Ada");
  }

  @Test
  void should_pass_if_pointer_is_used_after_filtering() {
    // GIVEN
    JsonArray actual = Json.createArrayBuilder().add("Ada").add("Grace").build();
    // WHEN/THEN
    assertThat(actual).filteredOn(value -> value.toString().contains("Grace")).at("/0").asString().isEqualTo("Grace");
  }

  @Test
  void should_fail_if_the_element_is_different() {
    // GIVEN
    JsonArray actual = Json.createArrayBuilder().add("Ada").add("Grace").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).first().asString().isEqualTo("Grace"));
    // THEN
    then(assertionError).hasMessageContaining("Grace");
  }

}
