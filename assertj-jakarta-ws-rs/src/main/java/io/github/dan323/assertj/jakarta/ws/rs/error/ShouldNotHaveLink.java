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
package io.github.dan323.assertj.jakarta.ws.rs.error;

import org.assertj.core.error.BasicErrorMessageFactory;
import org.assertj.core.error.ErrorMessageFactory;

import jakarta.ws.rs.core.Response;

/// Creates an error message indicating that a response should not have a link with a given relation.
///
/// @author dan323
public final class ShouldNotHaveLink extends BasicErrorMessageFactory {

  /// Creates a new [ShouldNotHaveLink].
  ///
  /// @param actual the actual response
  /// @param relation the link relation
  /// @return the created error message factory
  public static ErrorMessageFactory shouldNotHaveLink(final Response actual, final String relation) {
    return new ShouldNotHaveLink("%nExpecting actual:%n  %s%nnot to have a link with relation:%n  %s%nbut had:%n  %s", actual,
                                 relation, actual.getLink(relation));
  }

  private ShouldNotHaveLink(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
