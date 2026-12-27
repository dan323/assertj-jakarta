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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHavePersonal.shouldHavePersonal;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.UnsupportedEncodingException;

import org.junit.jupiter.api.Test;

import jakarta.mail.Address;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

class AddressAssert_hasPersonal_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Address actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasPersonal("Ada"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_name_differs() throws MessagingException, UnsupportedEncodingException {
    // GIVEN
    Address actual = new InternetAddress("ada@example.com", "Ada");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasPersonal("Grace"));
    // THEN
    then(assertionError).hasMessage(shouldHavePersonal(actual, "Grace", "Ada").create());
  }

  @Test
  void should_fail_if_there_is_no_name() throws MessagingException {
    // GIVEN
    Address actual = new InternetAddress("ada@example.com");
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).hasPersonal("Ada"));
    // THEN
    then(assertionError).hasMessage(shouldHavePersonal(actual, "Ada", null).create());
  }

  @Test
  void should_fail_if_expected_is_null() throws MessagingException {
    // GIVEN
    Address actual = new InternetAddress("ada@example.com");
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).hasPersonal(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The expected personal name should not be null");
  }

  @Test
  void should_pass_if_name_matches() throws MessagingException, UnsupportedEncodingException {
    // GIVEN
    Address actual = new InternetAddress("ada@example.com", "Ada");
    // WHEN/THEN
    assertThat(actual).hasPersonal("Ada");
  }

}
