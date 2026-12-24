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

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

/// Creates an error message indicating that a response should have a given media type.
///
/// @author dan323
public final class ShouldHaveMediaType extends BasicErrorMessageFactory {

  /// Creates a new [ShouldHaveMediaType].
  ///
  /// @param actual the actual response
  /// @param expected the expected media type
  /// @return the created error message factory
  public static ErrorMessageFactory shouldHaveMediaType(final Response actual, final MediaType expected) {
    return new ShouldHaveMediaType("%nExpecting actual:%n  %s%nto have media type:%n  %s%nbut had:%n  %s", actual, expected,
                                   actual.getMediaType());
  }

  private ShouldHaveMediaType(final String format, final Object... arguments) {
    super(format, arguments);
  }

}
