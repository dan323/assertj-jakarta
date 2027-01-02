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
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.received;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.Part;

class PartAssert_parts_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Part actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).parts());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_navigate_to_the_direct_parts() throws MessagingException {
    // GIVEN
    Part actual = multipartPart(textPart("Hello", "plain"), multipartPart(textPart("nested", "plain")));
    // WHEN/THEN
    assertThat(actual).parts().hasSize(2).element(1).parts().hasSize(1).first().textContent().isEqualTo("nested");
  }

  @Test
  void should_navigate_the_nested_parts_of_a_received_message() throws MessagingException, IOException {
    // GIVEN
    var message = message();
    message.setContent(multipart(multipartPart(textPart("Hello", "plain"), textPart("<p>Hello</p>", "html"))));
    var actual = (Part) ((Multipart) received(message).getContent()).getBodyPart(0);
    // WHEN/THEN
    assertThat(actual).parts().hasSize(2).element(1).htmlContent().isEqualTo("<p>Hello</p>");
  }

  @Test
  void should_keep_the_description() throws MessagingException {
    // GIVEN
    Part actual = multipartPart(textPart("Hello", "plain"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("body").parts().isEmpty());
    // THEN
    then(assertionError).hasMessageContaining("[body]");
  }

  @Test
  void should_fail_if_part_is_not_multipart() throws MessagingException {
    // GIVEN
    Part actual = textPart("Hello", "plain");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).parts());
    // THEN
    then(assertionError).hasMessage(shouldHaveContentType(actual, "multipart/*", "text/plain; charset=utf-8").create());
  }

}
