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
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldNotHaveStatus.shouldNotHaveStatus;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.Response;

class ResponseAssert_doesNotHaveStatus_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveStatus(500));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_the_status_code() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveStatus(200));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveStatus(actual, 200).create());
  }

  @Test
  void should_fail_if_actual_has_the_status() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveStatus(Response.Status.OK));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveStatus(actual, 200).create());
  }

  @Test
  void should_fail_if_status_is_null() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).doesNotHaveStatus((Response.Status) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The unexpected status should not be null");
  }

  @Test
  void should_pass_if_actual_has_another_status_code() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN/THEN
    assertThat(actual).doesNotHaveStatus(500);
  }

  @Test
  void should_pass_if_actual_has_another_status() {
    // GIVEN
    Response actual = Response.ok().build();
    // WHEN/THEN
    assertThat(actual).doesNotHaveStatus(Response.Status.INTERNAL_SERVER_ERROR);
  }

}
