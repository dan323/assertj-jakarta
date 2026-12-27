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

import jakarta.mail.Message;

/// Creates an error message indicating that a message should have a given content type.
///
/// @author dan323
public final class ShouldHaveContentType extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveContentType].
  ///
  /// @param actual the actual
  /// @param expected the expected
  /// @param contentType the content type
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveContentType(final Message actual, final String expected, final String contentType) {
    return new ShouldHaveContentType("%nExpecting message:%n  %s%nto have content type:%n  %s%nbut had:%n  %s", actual, expected,
                                     contentType);
  }

  private ShouldHaveContentType(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
