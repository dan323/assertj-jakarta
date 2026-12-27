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

import jakarta.mail.Flags;
import jakarta.mail.Message;

/// Creates an error message indicating that a message should have a given flag.
///
/// @author dan323
public final class ShouldHaveFlag extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveFlag].
  ///
  /// @param actual the actual
  /// @param flag the flag
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveFlag(final Message actual, final Flags.Flag flag) {
    return new ShouldHaveFlag("%nExpecting message:%n  %s%nto have flag:%n  %s", actual, nameOf(flag));
  }

  private static String nameOf(Flags.Flag flag) {
    if (flag == Flags.Flag.ANSWERED) {
      return "ANSWERED";
    }
    if (flag == Flags.Flag.DELETED) {
      return "DELETED";
    }
    if (flag == Flags.Flag.DRAFT) {
      return "DRAFT";
    }
    if (flag == Flags.Flag.FLAGGED) {
      return "FLAGGED";
    }
    if (flag == Flags.Flag.RECENT) {
      return "RECENT";
    }
    return flag == Flags.Flag.SEEN ? "SEEN" : "USER";
  }

  private ShouldHaveFlag(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
