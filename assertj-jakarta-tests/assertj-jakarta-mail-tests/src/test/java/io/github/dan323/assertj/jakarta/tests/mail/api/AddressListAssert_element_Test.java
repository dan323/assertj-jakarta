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
import static io.github.dan323.assertj.jakarta.tests.mail.util.AssertionsUtil.expectAssertionError;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.message;
import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

import jakarta.mail.Message.RecipientType;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

class AddressListAssert_element_Test {

  @Test
  void should_navigate_to_an_address() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("Ada <ada@example.com>, grace@example.com"));
    // WHEN/THEN
    assertThat(actual).recipients(RecipientType.TO).first().hasEmail("ada@example.com").hasPersonal("Ada");
  }

  @Test
  void should_keep_the_addresses_after_filtering() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("Ada <ada@example.com>, grace@example.com"));
    // WHEN/THEN
    assertThat(actual).recipients(RecipientType.TO).filteredOn(address -> address.toString().startsWith("grace"))
                      .containsOnlyAddresses("grace@example.com");
  }

  @Test
  void should_fail_on_the_element() throws MessagingException {
    // GIVEN
    var actual = message();
    actual.addRecipients(RecipientType.TO, InternetAddress.parse("Ada <ada@example.com>, grace@example.com"));
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).recipients(RecipientType.TO).element(1)
                                                                      .overridingErrorMessage("custom").hasNoPersonal()
                                                                      .hasPersonal("Grace"));
    // THEN
    then(assertionError).hasMessage("[AddressList element at index 1] custom");
  }

}
