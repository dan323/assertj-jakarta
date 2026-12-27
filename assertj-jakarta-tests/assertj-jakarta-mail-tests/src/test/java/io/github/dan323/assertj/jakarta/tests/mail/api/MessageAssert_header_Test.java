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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHeader.shouldHaveHeader;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;

class MessageAssert_header_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Message actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).header("X-Priority"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_there_is_no_such_header() {
    // GIVEN
    var actual = message();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).header("X-Priority"));
    // THEN
    then(assertionError).hasMessage(shouldHaveHeader(actual, "X-Priority").create());
  }

  @Test
  void should_fail_if_name_is_null() {
    // GIVEN
    var actual = message();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).header(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The header name should not be null");
  }

  @Test
  void should_navigate_to_all_the_values() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addHeader("X-Tag", "a");
    actual.addHeader("X-Tag", "b");
    // WHEN/THEN
    assertThat(actual).header("X-Tag").containsExactly("a", "b");
  }

}
