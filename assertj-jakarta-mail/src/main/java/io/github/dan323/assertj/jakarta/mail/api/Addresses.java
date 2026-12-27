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

import static java.util.Objects.requireNonNull;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import jakarta.mail.Address;
import jakarta.mail.internet.InternetAddress;

/// Compares email addresses, ignoring the case and the display names.
final class Addresses {

  private Addresses() {
    // utility class
  }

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
    return addresses == null ? List.of() : Arrays.stream(addresses).map(Addresses::email).toList();
  }

  static String normalized(String address) {
    return address.toLowerCase(Locale.ROOT);
  }

  static boolean sameAddresses(List<? extends String> actual, List<String> expected) {
    return sorted(actual).equals(sorted(expected));
  }

  private static List<String> sorted(List<? extends String> addresses) {
    return addresses.stream().map(Addresses::normalized).sorted().toList();
  }

}
