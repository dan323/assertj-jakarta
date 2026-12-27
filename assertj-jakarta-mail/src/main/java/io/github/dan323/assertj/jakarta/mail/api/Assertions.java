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

import jakarta.mail.Address;
import jakarta.mail.Message;
import jakarta.mail.Part;

/// The entry point for all Jakarta Mail assertions.
///
/// @author dan323
public class Assertions implements InstanceOfAssertFactories {

  /// Creates an assertion for the given [Message].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static MessageAssert assertThat(final Message actual) {
    return new MessageAssert(actual);
  }

  /// Creates an assertion for the given [Address].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static AddressAssert assertThat(final Address actual) {
    return new AddressAssert(actual);
  }

  /// Creates an assertion for the given [Part].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static PartAssert assertThat(final Part actual) {
    return new PartAssert(actual);
  }

  /// protected to avoid direct instantiation but allowing subclassing.
  protected Assertions() {
    // empty
  }

}
