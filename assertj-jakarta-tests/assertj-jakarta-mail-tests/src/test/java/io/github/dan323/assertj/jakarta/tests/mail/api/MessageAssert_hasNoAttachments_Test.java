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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveNoAttachments.shouldHaveNoAttachments;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipartPart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;

class MessageAssert_hasNoAttachments_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasNoAttachments());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_an_attachment() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("a.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasNoAttachments());
    // THEN
    then(assertionError).hasMessage(shouldHaveNoAttachments(actual, List.of("a.txt")).create());
  }

  @Test
  void should_fail_if_there_is_an_attachment_without_a_name() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    actual.setContent(multipart(attachment));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasNoAttachments());
    // THEN
    then(assertionError).hasMessage(shouldHaveNoAttachments(actual, List.of()).create());
  }

  @Test
  void should_pass_without_attachments() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello");
    // WHEN/THEN
    assertThat(actual).hasNoAttachments();
  }

}
