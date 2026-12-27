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
package io.github.dan323.assertj.jakarta.mail.api;

import static io.github.dan323.assertj.jakarta.mail.api.AssertionStates.withStateOf;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldContainAddresses.shouldContainAddresses;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldContainOnlyAddresses.shouldContainOnlyAddresses;
import static java.util.Objects.requireNonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.assertj.core.api.AbstractListAssert;
import org.assertj.core.api.ListAssert;

import jakarta.mail.Address;

/// Assertions for a list of [Address]es, including all the assertions available for a [List].
/// The assertions on a single element, such as [#first()], are [AddressAssert]s.
///
/// To create an instance of this class, navigate to it from a [MessageAssert], or use
/// [InstanceOfAssertFactories#ADDRESSES].
///
/// @author dan323
public class AddressListAssert extends AbstractListAssert<AddressListAssert, List<? extends Address>, Address, AddressAssert> {

  /// Creates a new assertion for the given addresses.
  ///
  /// @param actual the actual value
  protected AddressListAssert(final List<? extends Address> actual) {
    super(actual, AddressListAssert.class);
  }

  /// Verifies that the actual addresses contain the given ones, ignoring the case.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).recipients(Message.RecipientType.TO).containsAddresses("Ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).recipients(Message.RecipientType.TO).containsAddresses("alan@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if one of the given addresses is missing.
  public AddressListAssert containsAddresses(String... addresses) {
    isNotNull();
    List<String> expected = validated(addresses);
    Set<String> present = emailsOf(actual).stream().map(AddressAssert::normalized).collect(Collectors.toSet());
    List<String> missing = expected.stream().filter(address -> !present.contains(AddressAssert.normalized(address))).toList();
    if (!missing.isEmpty()) {
      throw assertionError(shouldContainAddresses(emailsOf(actual), expected, missing));
    }
    return myself;
  }

  /// Verifies that the actual addresses are exactly the given ones, in any order and ignoring the case.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).recipients(Message.RecipientType.TO).containsOnlyAddresses("grace@example.com", "ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).recipients(Message.RecipientType.TO).containsOnlyAddresses("ada@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if the actual addresses are not exactly the given ones.
  public AddressListAssert containsOnlyAddresses(String... addresses) {
    isNotNull();
    List<String> expected = validated(addresses);
    if (!sameAddresses(emailsOf(actual), expected)) {
      throw assertionError(shouldContainOnlyAddresses(emailsOf(actual), expected));
    }
    return myself;
  }

  /// Returns assertions on the email addresses.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com", "Ada"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).from().emails().containsExactly("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).from().emails().contains("grace@example.com");
  /// ```
  ///
  /// @return a new assertion object for the email addresses.
  /// @throws AssertionError if the actual value is `null`.
  public ListAssert<String> emails() {
    isNotNull();
    return withStateOf(info, new ListAssert<>(new ArrayList<>(emailsOf(actual))));
  }

  /// Returns assertions on the personal names of the addresses which have one.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com", "Ada"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).from().personals().containsExactly("Ada");
  ///
  /// // this assertion fails
  /// assertThat(message).from().personals().contains("Grace");
  /// ```
  ///
  /// @return a new assertion object for the personal names.
  /// @throws AssertionError if the actual value is `null`.
  public ListAssert<String> personals() {
    isNotNull();
    List<String> personals = new ArrayList<>(actual.stream().map(AddressAssert::personalOf).filter(Objects::nonNull).toList());
    return withStateOf(info, new ListAssert<>(personals));
  }

  @Override
  protected AddressAssert toAssert(Address value, String description) {
    return new AddressAssert(value).as(description);
  }

  @Override
  protected AddressListAssert newAbstractIterableAssert(Iterable<? extends Address> iterable) {
    List<Address> addresses = new ArrayList<>();
    iterable.forEach(addresses::add);
    return new AddressListAssert(addresses);
  }

  // the comparison of addresses, shared with MessageAssert

  static List<String> validated(String[] addresses) {
    requireNonNull(addresses, "The expected addresses should not be null");
    for (String address : addresses) {
      requireNonNull(address, "The expected addresses should not contain null");
    }
    return List.of(addresses);
  }

  static List<String> emailsOf(List<? extends Address> addresses) {
    return addresses.stream().map(AddressAssert::emailOf).toList();
  }

  static boolean sameAddresses(List<String> actual, List<String> expected) {
    return sorted(actual).equals(sorted(expected));
  }

  private static List<String> sorted(List<String> addresses) {
    return addresses.stream().map(AddressAssert::normalized).sorted().toList();
  }

}
