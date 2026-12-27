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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveAttachment.shouldHaveAttachment;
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
import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;

class MessageAssert_hasAttachment_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasAttachment("a.txt"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_such_attachment() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("a.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasAttachment("b.txt"));
    // THEN
    then(assertionError).hasMessage(shouldHaveAttachment(actual, "b.txt", List.of("a.txt")).create());
  }

  @Test
  void should_fail_if_file_name_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasAttachment(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected file name should not be null");
  }

  @Test
  void should_find_a_nested_attachment() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("a.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN/THEN
    assertThat(actual).hasAttachment("a.txt");
  }

  @Test
  void should_decode_the_name_in_a_received_message() throws MessagingException, IOException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("résumé.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN/THEN
    assertThat(received(actual)).hasAttachment("résumé.txt");
  }

}
