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
import static io.github.dan323.assertj.jakarta.mail.api.InstanceOfAssertFactories.ADDRESSES;
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.UnsupportedEncodingException;

import org.junit.jupiter.api.Test;

import jakarta.mail.Address;
import jakarta.mail.Message.RecipientType;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

class AddressesAssert_displayNames_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Address[] actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat((Object) actual).asInstanceOf(ADDRESSES).displayNames());
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_navigate_to_the_display_names() throws MessagingException, UnsupportedEncodingException {
    // GIVEN
    var actual = message();
    actual.setFrom(new InternetAddress("ada@example.com", "Ada"));
    // WHEN/THEN
    assertThat(actual).from().displayNames().containsExactly("Ada");
  }

  @Test
  void should_skip_addresses_without_a_name() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
    // WHEN/THEN
    assertThat(actual).recipients(RecipientType.TO).displayNames().isEmpty();
  }

  @Test
  void should_keep_the_names_after_filtering() throws MessagingException, UnsupportedEncodingException {
    // GIVEN
    var actual = message();
    actual.setFrom(new InternetAddress("ada@example.com", "Ada"));
    // WHEN/THEN
    assertThat(actual).from().filteredOn(address -> address.startsWith("ada")).displayNames().containsExactly("Ada");
  }

}
