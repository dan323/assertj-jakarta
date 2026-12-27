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

import java.util.List;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.mail.Message;

/// Creates an error message indicating that a message should have a given header.
///
/// @author dan323
public final class ShouldHaveHeader extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveHeader].
  ///
  /// @param actual the actual
  /// @param name the name
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveHeader(final Message actual, final String name) {
    return new ShouldHaveHeader("%nExpecting message:%n  %s%nto have header:%n  %s", actual, name);
  }

  /// Creates a new [ShouldHaveHeader].
  ///
  /// @param actual the actual
  /// @param name the name
  /// @param value the value
  /// @param values the values
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveHeader(final Message actual, final String name, final String value,
                                                     final List<String> values) {
    return new ShouldHaveHeader("%nExpecting message:%n  %s%nto have header %s with value:%n  %s%nbut its values were:%n  %s",
                                actual, name, value, values);
  }

  private ShouldHaveHeader(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
