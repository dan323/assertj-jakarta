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
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldNotHaveHeader.shouldNotHaveHeader;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.tests.ws.rs.util.CaseSensitiveHeadersResponse;
import jakarta.ws.rs.core.Response;

class ResponseAssert_doesNotHaveHeader_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveHeader("X-Other"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_expectation_is_not_met() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveHeader("X-Id"));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveHeader(actual, "X-Id").create());
  }

  @Test
  void should_pass_if_expectation_is_met() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN/THEN
    assertThat(actual).doesNotHaveHeader("X-Other");
  }

  @Test
  void should_fail_if_name_is_null() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).doesNotHaveHeader((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_fail_if_the_name_differs_only_in_case_whatever_the_implementation() {
    // GIVEN
    Response actual = new CaseSensitiveHeadersResponse().header("X-Id", "42");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveHeader("x-id"));
    // THEN
    then(assertionError).hasMessageContaining("x-id");
  }
}
