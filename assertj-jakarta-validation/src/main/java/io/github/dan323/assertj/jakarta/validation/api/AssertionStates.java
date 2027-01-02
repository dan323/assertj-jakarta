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
package io.github.dan323.assertj.jakarta.validation.api;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.WritableAssertionInfo;

/// Passes the state of an assertion on to the assertion navigated to.
final class AssertionStates {

  private AssertionStates() {
    // utility class
  }

  /// Copies the description, representation and overriding error message, as AssertJ does when navigating.
  static <A extends AbstractAssert<?, ?>> A withStateOf(WritableAssertionInfo info, A assertion) {
    assertion.getWritableAssertionInfo().description(info.description());
    assertion.getWritableAssertionInfo().useRepresentation(info.representation());
    assertion.getWritableAssertionInfo().overridingErrorMessage(info.overridingErrorMessage());
    return assertion;
  }

  /// Copies the same state to an assertion which is only delegated to, without calling a supplier of the overriding error
  /// message before an assertion fails.
  /// Not for an assertion returned to the caller, which could then no longer set its own message as a [String].
  static <A extends AbstractAssert<?, ?>> A withStateForDelegation(WritableAssertionInfo info, A delegate) {
    delegate.getWritableAssertionInfo().description(info.description());
    delegate.getWritableAssertionInfo().useRepresentation(info.representation());
    delegate.getWritableAssertionInfo().overridingErrorMessage(info::overridingErrorMessage);
    return delegate;
  }

}
