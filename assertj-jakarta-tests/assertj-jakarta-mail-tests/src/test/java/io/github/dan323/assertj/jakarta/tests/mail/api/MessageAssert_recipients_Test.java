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
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.Message.RecipientType;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

class MessageAssert_recipients_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).recipients(RecipientType.TO));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_navigate_to_the_addresses() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com"));
    actual.addRecipients(RecipientType.CC, InternetAddress.parse("grace@example.com"));
    // WHEN/THEN
    assertThat(actual).recipients(RecipientType.TO).emails().containsExactly("ada@example.com");
  }

  @Test
  void should_be_empty_if_there_are_none() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN/THEN
    assertThat(actual).recipients(RecipientType.TO).isEmpty();
  }

  @Test
  void should_keep_the_description() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com"));
    actual.addRecipients(RecipientType.CC, InternetAddress.parse("grace@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom")
                                                                      .recipients(RecipientType.TO).isEmpty());
    // THEN
    then(assertionError).hasMessage("custom");
  }

  @Test
  void should_fail_if_type_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).recipients(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The recipient type should not be null");
  }

}
