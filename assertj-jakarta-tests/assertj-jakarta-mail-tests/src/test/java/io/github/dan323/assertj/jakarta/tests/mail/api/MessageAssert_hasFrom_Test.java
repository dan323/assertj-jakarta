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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFrom.shouldHaveFrom;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.UnsupportedEncodingException;
import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

class MessageAssert_hasFrom_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFrom("ada@example.com"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_sender_differs() throws MessagingException {
    // GIVEN
    Message actual = message();
    actual.setFrom(new InternetAddress("ada@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFrom("grace@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveFrom(actual, List.of("grace@example.com"), List.of("ada@example.com")).create());
  }

  @Test
  void should_fail_if_there_is_no_sender() {
    // GIVEN
    Message actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFrom("ada@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveFrom(actual, List.of("ada@example.com"), List.of()).create());
  }

  @Test
  void should_fail_if_addresses_are_null() {
    // GIVEN
    Message actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFrom((String[]) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected addresses should not be null");
  }

  @Test
  void should_fail_if_an_address_is_null() {
    // GIVEN
    Message actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFrom((String) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected addresses should not contain null");
  }

  @Test
  void should_throw_if_the_message_cannot_be_read() {
    // GIVEN
    Message actual = new MimeMessage((Session) null) {
      @Override
      public String getHeader(String name, String delimiter) throws MessagingException {
        throw new MessagingException("broken");
      }

      @Override
      public String[] getHeader(String name) throws MessagingException {
        throw new MessagingException("broken");
      }
    };
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFrom("ada@example.com"));
    // THEN
    then(thrown).isInstanceOf(IllegalStateException.class).hasRootCauseMessage("broken");
  }

  @Test
  void should_pass_ignoring_the_display_name_and_the_case() throws MessagingException, UnsupportedEncodingException {
    // GIVEN
    Message actual = message();
    actual.setFrom(new InternetAddress("Ada@Example.com", "Ada"));
    // WHEN/THEN
    assertThat(actual).hasFrom("ada@example.com");
  }

}
