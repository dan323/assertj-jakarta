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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveReplyTo.shouldHaveReplyTo;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

class MessageAssert_hasReplyTo_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasReplyTo("ada@example.com"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_replies_go_elsewhere() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setReplyTo(InternetAddress.parse("ada@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasReplyTo("grace@example.com"));
    // THEN
    then(assertionError).hasMessage(shouldHaveReplyTo(actual, List.of("grace@example.com"), List.of("ada@example.com")).create());
  }

  @Test
  void should_pass_if_replies_go_to_the_address() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setReplyTo(InternetAddress.parse("ada@example.com"));
    // WHEN/THEN
    assertThat(actual).hasReplyTo("ada@example.com");
  }

  @Test
  void should_use_the_author_without_a_reply_to_header() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setFrom(new InternetAddress("ada@example.com"));
    // WHEN/THEN
    assertThat(actual).hasReplyTo("ada@example.com");
  }

}
