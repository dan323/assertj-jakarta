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
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipartPart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;

class MessageAssert_attachmentNames_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).attachmentNames());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_navigate_to_the_names() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("a.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN/THEN
    assertThat(actual).attachmentNames().containsExactly("a.txt");
  }

  @Test
  void should_skip_attachments_without_a_name() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    actual.setContent(multipart(attachment));
    // WHEN/THEN
    assertThat(actual).attachmentNames().isEmpty();
  }

  @Test
  void should_include_a_message_which_is_itself_an_attachment() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("notes");
    actual.setDisposition(Part.ATTACHMENT);
    actual.setFileName("a.txt");
    // WHEN/THEN
    assertThat(actual).attachmentNames().containsExactly("a.txt");
  }

}
