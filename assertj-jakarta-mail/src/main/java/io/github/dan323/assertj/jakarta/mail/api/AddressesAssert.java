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
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.assertj.core.api.AbstractListAssert;
import org.assertj.core.api.ListAssert;
import org.assertj.core.api.ObjectAssert;

import jakarta.mail.Address;
import jakarta.mail.internet.InternetAddress;

/// Assertions for email addresses, including all the assertions available for a [List] of them.
///
/// The elements are the email addresses, without the display names, so that the [List] assertions such as `contains`
/// compare them exactly. [#containsAddresses(String...)] and [#containsOnlyAddresses(String...)] ignore the case.
///
/// To create an instance of this class, navigate to it from a [MessageAssert], or use
/// [InstanceOfAssertFactories#ADDRESSES].
///
/// @author dan323
public class AddressesAssert extends AbstractListAssert<AddressesAssert, List<? extends String>, String, ObjectAssert<String>> {

  private final Map<String, String> displayNames;

  /// Creates a new assertion for the given addresses.
  ///
  /// @param addresses the actual addresses
  protected AddressesAssert(final Address[] addresses) {
    this(addresses == null ? null : emails(addresses), displayNamesOf(addresses));
  }

  private AddressesAssert(final List<String> emails, final Map<String, String> displayNames) {
    super(emails, AddressesAssert.class);
    this.displayNames = displayNames;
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
  public AddressesAssert containsAddresses(String... addresses) {
    isNotNull();
    List<String> expected = validated(addresses);
    Set<String> present = actual.stream().map(AddressesAssert::normalized).collect(Collectors.toSet());
    List<String> missing = expected.stream().filter(address -> !present.contains(normalized(address))).toList();
    if (!missing.isEmpty()) {
      throw assertionError(shouldContainAddresses(List.copyOf(actual), expected, missing));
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
  public AddressesAssert containsOnlyAddresses(String... addresses) {
    isNotNull();
    List<String> expected = validated(addresses);
    if (!sameAddresses(actual, expected)) {
      throw assertionError(shouldContainOnlyAddresses(List.copyOf(actual), expected));
    }
    return myself;
  }

  /// Returns assertions on the display names of the addresses which have one.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com", "Ada"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).from().displayNames().containsExactly("Ada");
  ///
  /// // this assertion fails
  /// assertThat(message).from().displayNames().contains("Grace");
  /// ```
  ///
  /// @return a new assertion object for the display names.
  /// @throws AssertionError if the actual value is `null`.
  public ListAssert<String> displayNames() {
    isNotNull();
    List<String> names = new ArrayList<>(actual.stream().map(displayNames::get).filter(Objects::nonNull).toList());
    return withStateOf(info, new ListAssert<>(names));
  }

  // the comparison of addresses, shared with MessageAssert

  static List<String> validated(String[] addresses) {
    requireNonNull(addresses, "The expected addresses should not be null");
    for (String address : addresses) {
      requireNonNull(address, "The expected addresses should not contain null");
    }
    return List.of(addresses);
  }

  static String email(Address address) {
    return address instanceof InternetAddress internet ? internet.getAddress() : address.toString();
  }

  static List<String> emails(Address[] addresses) {
    return addresses == null ? List.of() : Arrays.stream(addresses).map(AddressesAssert::email).toList();
  }

  static String normalized(String address) {
    return address.toLowerCase(Locale.ROOT);
  }

  static boolean sameAddresses(List<? extends String> actual, List<String> expected) {
    return sorted(actual).equals(sorted(expected));
  }

  private static List<String> sorted(List<? extends String> addresses) {
    return addresses.stream().map(AddressesAssert::normalized).sorted().toList();
  }

  @Override
  protected ObjectAssert<String> toAssert(String value, String description) {
    return new ObjectAssert<>(value).as(description);
  }

  @Override
  protected AddressesAssert newAbstractIterableAssert(Iterable<? extends String> iterable) {
    List<String> emails = new ArrayList<>();
    iterable.forEach(emails::add);
    return new AddressesAssert(emails, displayNames);
  }

  private static Map<String, String> displayNamesOf(Address[] addresses) {
    Map<String, String> names = new HashMap<>();
    if (addresses != null) {
      for (Address address : addresses) {
        if (address instanceof InternetAddress internet && internet.getPersonal() != null) {
          names.putIfAbsent(internet.getAddress(), internet.getPersonal());
        }
      }
    }
    return names;
  }

}
