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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveSender.shouldHaveSender;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_hasSender_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasSender("ada@example.com"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_sender_differs() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setHeader("Sender", "Ada <ada@example.com>");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasSender("grace@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveSender(actual, "grace@example.com", "ada@example.com").create());
  }

  @Test
  void should_fail_if_there_is_no_sender() {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasSender("ada@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveSender(actual, "ada@example.com", null).create());
  }

  @Test
  void should_fail_if_address_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasSender(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected address should not be null");
  }

  @Test
  void should_pass_ignoring_the_case() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setHeader("Sender", "Ada <ada@example.com>");
    // WHEN/THEN
    assertThat(actual).hasSender("Ada@Example.com");
  }

}
