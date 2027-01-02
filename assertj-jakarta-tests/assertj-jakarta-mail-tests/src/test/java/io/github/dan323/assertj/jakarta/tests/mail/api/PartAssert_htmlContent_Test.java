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
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.multipartPart;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.MessagingException;
import jakarta.mail.Part;

class PartAssert_htmlContent_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Part actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).htmlContent());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_part_has_no_html() throws MessagingException {
    // GIVEN
    Part actual = textPart("Hello", "plain");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).htmlContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveHtmlContent(actual).create());
  }

  @Test
  void should_fail_if_the_only_html_is_attached() throws MessagingException {
    // GIVEN
    var attachment = textPart("<p>Hello</p>", "html");
    attachment.setDisposition(Part.ATTACHMENT);
    Part actual = multipartPart(attachment);
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).htmlContent());
    // THEN
    then(assertionError).hasMessage(shouldHaveHtmlContent(actual).create());
  }

  @Test
  void should_keep_the_description() throws MessagingException {
    // GIVEN
    Part actual = textPart("<p>Hello</p>", "html");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("body").htmlContent().isEmpty());
    // THEN
    then(assertionError).hasMessageContaining("[body]");
  }

  @Test
  void should_return_the_content_of_an_html_part() throws MessagingException {
    // GIVEN
    Part actual = textPart("<p>Hello</p>", "html");
    // WHEN/THEN
    assertThat(actual).htmlContent().isEqualTo("<p>Hello</p>");
  }

  @Test
  void should_find_the_html_of_a_nested_multipart() throws MessagingException {
    // GIVEN
    Part actual = multipartPart(multipartPart(textPart("Hello", "plain"), textPart("<p>Hello</p>", "html")));
    // WHEN/THEN
    assertThat(actual).htmlContent().isEqualTo("<p>Hello</p>");
  }

}
