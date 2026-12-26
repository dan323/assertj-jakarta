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
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldContainHeader.shouldContainHeader;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveHeader.shouldHaveHeader;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.MockMakers;

import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.Response;

class ResponseAssert_hasHeader_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Id", "42"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_header_has_another_value() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Id", "7"));
    // THEN
    then(assertionError).hasMessage(shouldHaveHeader(actual, "X-Id", "7", List.of("42")).create());
  }

  @Test
  void should_fail_if_header_is_absent() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Other", "7"));
    // THEN
    then(assertionError).hasMessage(shouldHaveHeader(actual, "X-Other", "7", null).create());
  }

  @Test
  void should_fail_if_name_is_null() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader(null, "42"));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_fail_if_value_is_null() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader("X-Id", null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header value should not be null");
  }

  @Test
  void should_pass_if_actual_has_the_header_value() {
    // GIVEN
    Response actual = Response.ok().type("application/json;charset=UTF-8").header("X-Id", "42").build();
    // WHEN/THEN
    assertThat(actual).hasHeader("x-id", "42");
  }

  @Test
  void should_fail_if_actual_is_null_with_String() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("x-id"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_with_String_if_expectation_is_not_met() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Other"));
    // THEN
    then(assertionError).hasMessage(shouldContainHeader(actual, "X-Other").create());
  }

  @Test
  void should_pass_with_String_if_expectation_is_met() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN/THEN
    assertThat(actual).hasHeader("x-id");
  }

  @Test
  void should_fail_if_name_is_null_with_String() {
    // GIVEN
    Response actual = Response.ok().header("X-Id", "42").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_ignore_the_case_of_the_name_whatever_the_implementation() {
    // GIVEN
    Response actual = responseWithCaseSensitiveHeaders(Map.of("X-Id", "42"));
    // WHEN/THEN
    assertThat(actual).hasHeader("x-id").hasHeader("x-ID", "42");
  }

  @Test
  void should_find_the_value_among_names_differing_in_case() {
    // GIVEN
    Response actual = responseWithCaseSensitiveHeaders(Map.of("X-Id", "42", "x-id", "7"));
    // WHEN/THEN
    assertThat(actual).hasHeader("X-ID", "42").hasHeader("X-ID", "7");
  }

  // the maps of Jersey 4 ignore the case of the names, unlike those of other implementations
  private static Response responseWithCaseSensitiveHeaders(Map<String, String> headers) {
    // the subclass mock maker does not attach an agent to the JVM
    Response response = mock(Response.class, withSettings().mockMaker(MockMakers.SUBCLASS));
    when(response.getStringHeaders()).thenReturn(new MultivaluedHashMap<>(headers));
    return response;
  }

}
