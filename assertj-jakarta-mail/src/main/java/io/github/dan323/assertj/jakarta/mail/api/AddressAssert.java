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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveEmail.shouldHaveEmail;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveNoPersonal.shouldHaveNoPersonal;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHavePersonal.shouldHavePersonal;
import static java.util.Objects.requireNonNull;

import java.util.Locale;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractStringAssert;

import jakarta.mail.Address;
import jakarta.mail.internet.InternetAddress;

/// Assertions for [Address].
///
/// The email address of an [InternetAddress] is its [InternetAddress#getAddress()], and the one of another kind of address
/// its text.
///
/// @author dan323
public class AddressAssert extends AbstractAssert<AddressAssert, Address> {

  /// Creates a new [AddressAssert].
  ///
  /// @param actual the actual value to verify
  protected AddressAssert(final Address actual) {
    super(actual, AddressAssert.class);
  }

  /// Verifies that the actual [Address] has the given email address, ignoring the case.
  ///
  /// Example:
  ///
  /// ```java
  /// Address address = new InternetAddress("ada@example.com", "Ada");
  ///
  /// // this assertion succeeds
  /// assertThat(address).hasEmail("Ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(address).hasEmail("grace@example.com");
  /// ```
  ///
  /// @param expected the expected email address.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected email address is `null`.
  /// @throws AssertionError if the actual [Address] is `null`.
  /// @throws AssertionError if the actual [Address] has another email address.
  public AddressAssert hasEmail(String expected) {
    isNotNull();
    requireNonNull(expected, "The expected email address should not be null");
    if (!normalized(emailOf(actual)).equals(normalized(expected))) {
      throw assertionError(shouldHaveEmail(actual, expected, emailOf(actual)));
    }
    return myself;
  }

  /// Verifies that the actual [Address] has the given personal name.
  ///
  /// Example:
  ///
  /// ```java
  /// Address address = new InternetAddress("ada@example.com", "Ada");
  ///
  /// // this assertion succeeds
  /// assertThat(address).hasPersonal("Ada");
  ///
  /// // this assertion fails
  /// assertThat(address).hasPersonal("Grace");
  /// ```
  ///
  /// @param expected the expected personal name.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected name is `null`.
  /// @throws AssertionError if the actual [Address] is `null`.
  /// @throws AssertionError if the actual [Address] has another personal name or none.
  public AddressAssert hasPersonal(String expected) {
    isNotNull();
    requireNonNull(expected, "The expected personal name should not be null");
    String personal = personalOf(actual);
    if (!expected.equals(personal)) {
      throw assertionError(shouldHavePersonal(actual, expected, personal));
    }
    return myself;
  }

  /// Verifies that the actual [Address] has no personal name.
  ///
  /// Example:
  ///
  /// ```java
  /// Address address = new InternetAddress("ada@example.com");
  ///
  /// // this assertion succeeds
  /// assertThat(address).hasNoPersonal();
  ///
  /// // this assertion fails
  /// assertThat((Address) new InternetAddress("ada@example.com", "Ada")).hasNoPersonal();
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Address] is `null`.
  /// @throws AssertionError if the actual [Address] has a personal name.
  public AddressAssert hasNoPersonal() {
    isNotNull();
    String personal = personalOf(actual);
    if (personal != null) {
      throw assertionError(shouldHaveNoPersonal(actual, personal));
    }
    return myself;
  }

  /// Returns assertions on the email address.
  ///
  /// Example:
  ///
  /// ```java
  /// Address address = new InternetAddress("ada@example.com");
  ///
  /// // this assertion succeeds
  /// assertThat(address).email().endsWith("@example.com");
  ///
  /// // this assertion fails
  /// assertThat(address).email().startsWith("grace");
  /// ```
  ///
  /// @return a new assertion object for the email address.
  /// @throws AssertionError if the actual [Address] is `null`.
  public AbstractStringAssert<?> email() {
    isNotNull();
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(emailOf(actual)));
  }

  /// Returns assertions on the personal name, such as `Ada` in `Ada <ada@example.com>`.
  ///
  /// Example:
  ///
  /// ```java
  /// Address address = new InternetAddress("ada@example.com", "Ada Lovelace");
  ///
  /// // this assertion succeeds
  /// assertThat(address).personal().startsWith("Ada");
  ///
  /// // this assertion fails
  /// assertThat(address).personal().startsWith("Grace");
  /// ```
  ///
  /// @return a new assertion object for the personal name.
  /// @throws AssertionError if the actual [Address] is `null`.
  /// @throws AssertionError if the actual [Address] has no personal name.
  public AbstractStringAssert<?> personal() {
    isNotNull();
    String personal = personalOf(actual);
    if (personal == null) {
      throw assertionError(shouldHavePersonal(actual));
    }
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(personal));
  }

  static String emailOf(Address address) {
    return address instanceof InternetAddress internet ? internet.getAddress() : address.toString();
  }

  static String personalOf(Address address) {
    return address instanceof InternetAddress internet ? internet.getPersonal() : null;
  }

  static String normalized(String email) {
    return email.toLowerCase(Locale.ROOT);
  }

}
