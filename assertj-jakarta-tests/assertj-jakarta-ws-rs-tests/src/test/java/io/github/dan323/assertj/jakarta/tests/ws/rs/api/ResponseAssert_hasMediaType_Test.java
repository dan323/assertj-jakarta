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
package io.github.dan323.assertj.jakarta.tests.ws.rs.api;

import static io.github.dan323.assertj.jakarta.tests.ws.rs.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.ws.rs.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveMediaType.shouldHaveMediaType;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

class ResponseAssert_hasMediaType_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasMediaType(MediaType.APPLICATION_JSON_TYPE));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_another_media_type() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasMediaType(MediaType.TEXT_PLAIN_TYPE));
    // THEN
    then(assertionError).hasMessage(shouldHaveMediaType(actual, MediaType.TEXT_PLAIN_TYPE).create());
  }

  @Test
  void should_fail_if_media_type_is_null() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasMediaType((MediaType) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected media type should not be null");
  }

  @Test
  void should_pass_if_actual_has_the_media_type_ignoring_parameters() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN/THEN
    assertThat(actual).hasMediaType(MediaType.APPLICATION_JSON_TYPE);
  }

  @Test
  void should_fail_if_actual_is_null_with_a_string() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasMediaType("application/json"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_another_media_type_than_the_string() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasMediaType("application/problem+json"));
    // THEN
    then(assertionError).hasMessage(shouldHaveMediaType(actual, new MediaType("application", "problem+json")).create());
  }

  @Test
  void should_fail_if_actual_has_no_media_type() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasMediaType("application/json"));
    // THEN
    then(assertionError).hasMessage(shouldHaveMediaType(actual, MediaType.APPLICATION_JSON_TYPE).create());
  }

  @Test
  void should_fail_if_string_is_null() {
    // GIVEN
    Response actual = Response.ok().type("application/json").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasMediaType((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected media type should not be null");
  }

  @Test
  void should_fail_if_string_is_not_a_media_type() {
    // GIVEN
    Response actual = Response.ok().type("application/json").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasMediaType("application/"));
    // THEN
    then(thrown).isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void should_pass_if_actual_has_the_media_type_of_the_string_ignoring_case_and_parameters() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").build();
    // WHEN/THEN
    assertThat(actual).hasMediaType("Application/JSON");
  }

}
