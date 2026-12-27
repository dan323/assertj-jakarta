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
package io.github.dan323.assertj.jakarta.tests.mail.api;

import static io.github.dan323.assertj.jakarta.mail.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHeader.shouldHaveHeader;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_hasHeader_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Priority"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_is_null_with_a_value() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Priority", "1"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_such_header() {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Priority"));
    // THEN
    then(assertionError).hasMessage(shouldHaveHeader(actual, "X-Priority").create());
  }

  @Test
  void should_fail_if_value_differs() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setHeader("X-Priority", "1");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasHeader("X-Priority", "5"));
    // THEN
    then(assertionError).hasMessage(shouldHaveHeader(actual, "X-Priority", "5", List.of("1")).create());
  }

  @Test
  void should_fail_if_name_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_fail_if_name_is_null_with_a_value() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader(null, "1"));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_fail_if_value_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasHeader("X-Priority", null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected header value should not be null");
  }

  @Test
  void should_pass_whatever_the_case_of_the_name() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setHeader("X-Priority", "1");
    // WHEN/THEN
    assertThat(actual).hasHeader("x-priority");
  }

  @Test
  void should_compare_decoded_values() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setHeader("X-Name", "=?utf-8?Q?Z=C3=BCrich?=");
    // WHEN/THEN
    assertThat(actual).hasHeader("X-Name", "Zürich");
  }

}
