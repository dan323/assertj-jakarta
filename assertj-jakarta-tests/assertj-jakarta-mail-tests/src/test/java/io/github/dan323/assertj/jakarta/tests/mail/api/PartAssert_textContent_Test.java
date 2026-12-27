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
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipartPart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeBodyPart;

class PartAssert_textContent_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    MimeBodyPart actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).textContent());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_text() throws MessagingException {
    // GIVEN
    var actual = textPart("<p>Hello</p>", "html");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).textContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveTextContent(actual).create());
  }

  @Test
  void should_navigate_to_the_text() throws MessagingException {
    // GIVEN
    var actual = textPart("Hello", "plain");
    // WHEN/THEN
    assertThat(actual).textContent().isEqualTo("Hello");
  }

  @Test
  void should_find_the_text_in_a_multipart() throws MessagingException {
    // GIVEN
    var actual = multipartPart(textPart("Hello", "plain"));
    // WHEN/THEN
    assertThat(actual).textContent().isEqualTo("Hello");
  }

}
