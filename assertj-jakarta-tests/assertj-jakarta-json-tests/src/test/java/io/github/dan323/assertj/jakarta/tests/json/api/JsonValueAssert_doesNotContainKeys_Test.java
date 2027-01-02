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
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonObject.shouldBeJsonObject;
import static io.github.dan323.assertj.jakarta.json.error.ShouldNotContainJsonKeys.shouldNotContainJsonKeys;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.Set;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonValue;

class JsonValueAssert_doesNotContainKeys_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonValue actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotContainKeys("password"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_is_not_an_object() {
    // GIVEN
    JsonValue actual = Json.createArrayBuilder().add("password").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotContainKeys("password"));
    // THEN
    then(assertionError).hasMessage(shouldBeJsonObject(actual).create());
  }

  @Test
  void should_fail_and_list_only_the_keys_found() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotContainKeys("password", "name"));
    // THEN
    then(assertionError).hasMessage(shouldNotContainJsonKeys(actual, Set.of("name")).create());
  }

  @Test
  void should_fail_if_key_has_a_json_null_value() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().addNull("token").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotContainKeys("token"));
    // THEN
    then(assertionError).hasMessage(shouldNotContainJsonKeys(actual, Set.of("token")).create());
  }

  @Test
  void should_pass_if_actual_contains_none_of_the_keys() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN/THEN
    assertThat(actual).doesNotContainKeys("password", "token");
  }

  @Test
  void should_pass_if_no_keys_are_given() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN/THEN
    assertThat(actual).doesNotContainKeys();
  }

  @Test
  void should_fail_if_keys_is_null() {
    // GIVEN
    JsonValue actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).doesNotContainKeys((String[]) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The unexpected keys should not be null");
  }

}
