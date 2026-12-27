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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveTextContent.shouldHaveTextContent;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipartPart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.received;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.IOException;
import java.io.UncheckedIOException;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;

class MessageAssert_textContent_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).textContent());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_message_is_html_only() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("<p>Hello</p>", "utf-8", "html");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).textContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveTextContent(actual).create());
  }

  @Test
  void should_fail_if_the_only_text_is_an_attachment() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("attached notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    actual.setContent(multipart(textPart("<p>Hello</p>", "html"), attachment));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).textContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveTextContent(actual).create());
  }

  @Test
  void should_pass_with_a_plain_text_message_not_yet_saved() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello Ada");
    // WHEN/THEN
    assertThat(actual).textContent().isEqualTo("Hello Ada");
  }

  @Test
  void should_find_the_text_in_nested_multiparts_not_yet_saved() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("attached notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    var alternative = multipartPart(textPart("<p>Hello</p>", "html"), textPart("Hello Ada", "plain"));
    actual.setContent(multipart(attachment, multipartPart(alternative)));
    // WHEN/THEN
    assertThat(actual).textContent().isEqualTo("Hello Ada");
  }

  @Test
  void should_find_the_text_of_a_received_message() throws MessagingException, IOException {
    // GIVEN
    var actual = message();
    var attachment = textPart("attached notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    var alternative = multipartPart(textPart("<p>Hello</p>", "html"), textPart("Hello Ada", "plain"));
    actual.setContent(multipart(attachment, multipartPart(alternative)));
    // WHEN/THEN
    assertThat(received(actual)).textContent().isEqualTo("Hello Ada");
  }

  @Test
  void should_keep_the_description() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello Ada");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom").textContent()
                                                                      .isEqualTo("Hello Grace"));
    // THEN
    then(assertionError).hasMessage("custom");
  }

  @Test
  void should_throw_if_the_content_cannot_be_read() throws MessagingException {
    // GIVEN
    Message actual = new MimeMessage((Session) null) {
      @Override
      public Object getContent() throws IOException {
        throw new IOException("broken");
      }
    };
    actual.setText("Hello");
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).textContent());
    // THEN
    then(thrown).isInstanceOf(UncheckedIOException.class).hasRootCauseMessage("broken");
  }

}
