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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveSentDate.shouldHaveSentDate;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.time.Instant;
import java.util.Date;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_sentDate_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).sentDate());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_sent_date() {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).sentDate());
    // THEN
    then(assertionError).hasMessage(shouldHaveSentDate(actual).create());
  }

  @Test
  void should_navigate_to_the_sent_date() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setSentDate(Date.from(Instant.parse("2026-01-02T03:04:05Z")));
    // WHEN/THEN
    assertThat(actual).sentDate().isEqualTo(Instant.parse("2026-01-02T03:04:05Z"));
  }

}
