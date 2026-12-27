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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHtmlContent.shouldHaveHtmlContent;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.received;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_htmlContent_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).htmlContent());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_message_is_plain_text_only() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).htmlContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveHtmlContent(actual).create());
  }

  @Test
  void should_find_the_html_part() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setContent(multipart(textPart("Hello", "plain"), textPart("<p>Hello</p>", "html")));
    // WHEN/THEN
    assertThat(actual).htmlContent().isEqualTo("<p>Hello</p>");
  }

  @Test
  void should_find_the_html_of_a_received_message() throws MessagingException, IOException {
    // GIVEN
    var actual = message();
    actual.setContent(multipart(textPart("Hello", "plain"), textPart("<p>Hello</p>", "html")));
    // WHEN/THEN
    assertThat(received(actual)).htmlContent().isEqualTo("<p>Hello</p>");
  }

}
