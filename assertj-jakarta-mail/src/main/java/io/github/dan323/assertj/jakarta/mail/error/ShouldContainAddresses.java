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

/// Creates an error message indicating that addresses should contain given ones.
///
/// @author dan323
public final class ShouldContainAddresses extends BasicErrorMessageFactory {

  /// Creates a new [ShouldContainAddresses].
  ///
  /// @param actual the actual
  /// @param expected the expected
  /// @param missing the missing
  /// @return the created error message factory
  public static ErrorMessageFactory shouldContainAddresses(final List<String> actual, final List<String> expected,
                                                           final List<String> missing) {
    return new ShouldContainAddresses("%nExpecting addresses:%n  %s%nto contain:%n  %s%nbut could not find:%n  %s", actual,
                                      expected, missing);
  }

  private ShouldContainAddresses(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
