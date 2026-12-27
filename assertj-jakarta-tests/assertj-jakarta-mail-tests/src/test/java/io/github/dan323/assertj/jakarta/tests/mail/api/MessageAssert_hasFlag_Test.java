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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFlag.shouldHaveFlag;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Flags;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_hasFlag_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.SEEN));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_flag_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasFlag(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected flag should not be null");
  }

  @Test
  void should_pass_if_the_flag_is_set() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.setFlag(Flags.Flag.SEEN, true);
    // WHEN/THEN
    assertThat(actual).hasFlag(Flags.Flag.SEEN);
  }

  @Test
  void should_fail_if_ANSWERED_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.ANSWERED));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.ANSWERED).create());
  }

  @Test
  void should_fail_if_DELETED_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.DELETED));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.DELETED).create());
  }

  @Test
  void should_fail_if_DRAFT_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.DRAFT));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.DRAFT).create());
  }

  @Test
  void should_fail_if_FLAGGED_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.FLAGGED));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.FLAGGED).create());
  }

  @Test
  void should_fail_if_RECENT_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.RECENT));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.RECENT).create());
  }

  @Test
  void should_fail_if_SEEN_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.SEEN));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.SEEN).create());
  }

  @Test
  void should_fail_if_USER_is_not_set() throws MessagingException {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasFlag(Flags.Flag.USER));
    // THEN
    then(assertionError).hasMessage(shouldHaveFlag(actual, Flags.Flag.USER).create());
  }

}
