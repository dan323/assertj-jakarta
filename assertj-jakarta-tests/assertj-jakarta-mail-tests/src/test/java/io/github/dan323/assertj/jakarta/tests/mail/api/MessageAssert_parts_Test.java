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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveContentType.shouldHaveContentType;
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

class MessageAssert_parts_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).parts());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_navigate_to_the_direct_parts() throws MessagingException {
    // GIVEN
    var actual = message();
    var attachment = textPart("notes", "plain");
    attachment.setDisposition(Part.ATTACHMENT);
    attachment.setFileName("a.txt");
    actual.setContent(multipart(textPart("Hello", "plain"), multipartPart(attachment)));
    // WHEN/THEN
    assertThat(actual).parts().hasSize(2).first().textContent().isEqualTo("Hello");
  }

  @Test
  void should_fail_if_message_is_not_multipart() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).parts());
    // THEN
    then(assertionError).hasMessage(shouldHaveContentType(actual, "multipart/*", "text/plain; charset=us-ascii").create());
  }

}
