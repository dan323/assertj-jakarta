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
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_hasContentType_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasContentType("text/plain"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_type_differs() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("<p>Hello</p>", "utf-8", "html");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasContentType("text/plain"));
    // THEN
    then(assertionError).hasMessage(shouldHaveContentType(actual, "text/plain", "text/html; charset=utf-8").create());
  }

  @Test
  void should_fail_if_type_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasContentType(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected content type should not be null");
  }

  @Test
  void should_pass_ignoring_the_parameters() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setText("Hello");
    // WHEN/THEN
    assertThat(actual).hasContentType("text/plain");
  }

  @Test
  void should_accept_a_wildcard() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setContent(multipart(textPart("Hello", "plain")));
    // WHEN/THEN
    assertThat(actual).hasContentType("multipart/*");
  }

}
