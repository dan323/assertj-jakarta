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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveRecipients.shouldHaveRecipients;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.Message.RecipientType;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

class MessageAssert_hasRecipients_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasRecipients(RecipientType.TO, "ada@example.com"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_a_recipient_is_not_expected() throws MessagingException {
    // GIVEN
    Message actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasRecipients(RecipientType.TO, "ada@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveRecipients(actual, RecipientType.TO, List.of("ada@example.com"),
                                                         List.of("ada@example.com", "grace@example.com")).create());
  }

  @Test
  void should_fail_if_recipients_are_of_another_type() throws MessagingException {
    // GIVEN
    Message actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasRecipients(RecipientType.CC, "ada@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveRecipients(actual, RecipientType.CC, List.of("ada@example.com"),
                                                         List.of()).create());
  }

  @Test
  void should_fail_if_type_is_null() {
    // GIVEN
    Message actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasRecipients(null, "ada@example.com"));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The recipient type should not be null");
  }

  @Test
  void should_fail_if_addresses_are_null() {
    // GIVEN
    Message actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasRecipients(RecipientType.TO, (String[]) null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected addresses should not be null");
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
    var thrown = catchThrowable(() -> assertThat(actual).hasRecipients(RecipientType.TO, "ada@example.com"));
    // THEN
    then(thrown).isInstanceOf(IllegalStateException.class).hasRootCauseMessage("broken");
  }

  @Test
  void should_pass_whatever_the_order() throws MessagingException {
    // GIVEN
    Message actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
    // WHEN/THEN
    assertThat(actual).hasRecipients(RecipientType.TO, "grace@example.com", "ada@example.com");
  }

  @Test
  void should_pass_if_there_are_none_as_expected() throws MessagingException {
    // GIVEN
    Message actual = message();
    // WHEN/THEN
    assertThat(actual).hasRecipients(RecipientType.BCC);
  }

}
