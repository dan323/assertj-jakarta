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
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveStatus.shouldHaveStatus;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.assertj.core.presentation.HexadecimalRepresentation;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;

class WebApplicationExceptionAssert_response_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    WebApplicationException actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).response());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_keep_the_description() {
    // GIVEN
    var actual = new NotFoundException();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("lookup").response().hasStatus(200));
    // THEN
    then(assertionError).hasMessage("[lookup] " + shouldHaveStatus(actual.getResponse(), 200).create());
  }

  @Test
  void should_keep_the_description_as_is() {
    // GIVEN
    var actual = new NotFoundException();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("lookup %s", "%n").response().hasStatus(200));
    // THEN
    then(assertionError).hasMessage("[lookup %n] " + shouldHaveStatus(actual.getResponse(), 200).create());
  }

  @Test
  void should_keep_the_overriding_error_message() {
    // GIVEN
    var actual = new NotFoundException();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("100% custom")
                                                                      .response()
                                                                      .hasStatus(200));
    // THEN
    then(assertionError).hasMessage("100% custom");
  }

  @Test
  void should_allow_another_error_message_on_the_response() {
    // GIVEN
    var actual = new NotFoundException();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).response()
                                                                      .withFailMessage("on the response")
                                                                      .hasStatus(200));
    // THEN
    then(assertionError).hasMessage("on the response");
  }

  @Test
  void should_allow_overriding_the_error_message_on_the_response() {
    // GIVEN
    var actual = new NotFoundException();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).response()
                                                                      .overridingErrorMessage("on the response")
                                                                      .hasStatus(200));
    // THEN
    then(assertionError).hasMessage("on the response");
  }

  @Test
  void should_keep_the_representation() {
    // GIVEN
    var actual = new NotFoundException();
    var representation = new HexadecimalRepresentation();
    // WHEN
    var result = assertThat(actual).withRepresentation(representation).response();
    // THEN
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
  }

  @Test
  void should_navigate_to_the_response() {
    // GIVEN
    var actual = new NotFoundException("No such user");
    // WHEN/THEN
    assertThat(actual).hasMessage("No such user")
                      .response()
                      .hasStatus(404);
  }

}
