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
package io.github.dan323.assertj.jakarta.json.api;

import java.util.function.Consumer;

import org.assertj.core.api.AbstractSoftAssertions;
import org.assertj.core.api.SoftAssertionsProvider;
import org.assertj.core.api.StandardSoftAssertionsProvider;

/// Soft assertions of AssertJ Jakarta JSON Processing and of `assertj-core`, which report all the failures together.
///
/// @author dan323
public class JsonSoftAssertions extends AbstractSoftAssertions
    implements StandardSoftAssertionsProvider, JsonSoftAssertionsProvider {

  /// Creates new soft assertions, whose failures are reported by [#assertAll()].
  public JsonSoftAssertions() {
    // empty
  }

  /// Runs the given assertions and reports all their failures together.
  ///
  /// Example:
  ///
  /// ```java
  /// // this succeeds if both assertions do
  /// JsonSoftAssertions.assertSoftly(softly -> {
  ///   softly.assertThat(actual).at("/name").isString("Bob");
  ///   softly.assertThat(actual).at("/age").isNumber(40);
  /// });
  /// ```
  ///
  /// @param softly the assertions to run.
  /// @throws AssertionError if any of the assertions fails.
  public static void assertSoftly(Consumer<JsonSoftAssertions> softly) {
    SoftAssertionsProvider.assertSoftly(JsonSoftAssertions.class, softly);
  }

}
