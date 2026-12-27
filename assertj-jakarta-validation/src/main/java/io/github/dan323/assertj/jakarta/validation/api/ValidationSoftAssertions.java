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

import java.util.function.Consumer;

import org.assertj.core.api.AbstractSoftAssertions;
import org.assertj.core.api.SoftAssertionsProvider;
import org.assertj.core.api.StandardSoftAssertionsProvider;

/// Soft assertions of AssertJ Jakarta Validation and of `assertj-core`, which report all the failures together.
///
/// @author dan323
public class ValidationSoftAssertions extends AbstractSoftAssertions
    implements StandardSoftAssertionsProvider, ValidationSoftAssertionsProvider {

  /// Creates new soft assertions, whose failures are reported by [#assertAll()].
  public ValidationSoftAssertions() {
    // empty
  }

  /// Runs the given assertions and reports all their failures together.
  ///
  /// Example:
  ///
  /// ```java
  /// // this succeeds if both assertions do
  /// ValidationSoftAssertions.assertSoftly(softly -> {
  ///   softly.assertThat(actual).hasViolation("name");
  ///   softly.assertThat(actual).hasViolation("email");
  /// });
  /// ```
  ///
  /// @param softly the assertions to run.
  /// @throws AssertionError if any of the assertions fails.
  public static void assertSoftly(Consumer<ValidationSoftAssertions> softly) {
    SoftAssertionsProvider.assertSoftly(ValidationSoftAssertions.class, softly);
  }

}
