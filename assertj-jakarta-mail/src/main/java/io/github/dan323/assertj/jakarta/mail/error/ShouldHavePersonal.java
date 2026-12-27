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
package io.github.dan323.assertj.jakarta.mail.error;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.mail.Address;

/// Creates an error message indicating that an address should have a given personal name.
///
/// @author dan323
public final class ShouldHavePersonal extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHavePersonal].
  ///
  /// @param actual the actual
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHavePersonal(final Address actual) {
    return new ShouldHavePersonal("%nExpecting address:%n  %s%nto have a personal name", actual);
  }

  /// Creates a new [ShouldHavePersonal].
  ///
  /// @param actual the actual
  /// @param expected the expected
  /// @param personal the personal
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHavePersonal(final Address actual, final String expected, final String personal) {
    return new ShouldHavePersonal("%nExpecting address:%n  %s%nto have personal name:%n  %s%nbut had:%n  %s", actual, expected,
                                  personal);
  }

  private ShouldHavePersonal(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
