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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFileName.shouldHaveFileName;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeBodyPart;

class PartAssert_hasFileName_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    MimeBodyPart actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFileName("a.txt"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_file_name_differs() throws MessagingException {
    // GIVEN
    var actual = textPart("Hello", "plain");
    actual.setFileName("a.txt");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFileName("b.txt"));
    // THEN
    then(assertionError).hasMessage(shouldHaveFileName(actual, "b.txt", "a.txt").create());
  }

  @Test
  void should_fail_if_there_is_no_file_name() throws MessagingException {
    // GIVEN
    var actual = textPart("Hello", "plain");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFileName("a.txt"));
    // THEN
    then(assertionError).hasMessage(shouldHaveFileName(actual, "a.txt", null).create());
  }

  @Test
  void should_fail_if_expected_is_null() throws MessagingException {
    // GIVEN
    var actual = textPart("Hello", "plain");
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFileName(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected file name should not be null");
  }

  @Test
  void should_pass_if_file_name_matches() throws MessagingException {
    // GIVEN
    var actual = textPart("Hello", "plain");
    actual.setFileName("a.txt");
    // WHEN/THEN
    assertThat(actual).hasFileName("a.txt");
  }

  @Test
  void should_throw_if_the_part_cannot_be_read() {
    // GIVEN
    var actual = new MimeBodyPart() {
      @Override
      public String getFileName() throws MessagingException {
        throw new MessagingException("broken");
      }
    };
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFileName("a.txt"));
    // THEN
    then(thrown).isInstanceOf(IllegalStateException.class).hasRootCauseMessage("broken");
  }

}
