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

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

/// The entry point for all Jakarta JSON Processing assertions.
///
/// @author dan323
public class Assertions implements InstanceOfAssertFactories {

  /// Creates an assertion for the given [JsonValue].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static JsonValueAssert assertThat(final JsonValue actual) {
    return new JsonValueAssert(actual);
  }

  /// Creates an assertion for the given [JsonObject].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static JsonObjectAssert assertThat(final JsonObject actual) {
    return new JsonObjectAssert(actual);
  }

  /// Creates an assertion for the given [JsonArray].
  ///
  /// @param actual the actual value
  /// @return the created assertion
  public static JsonArrayAssert assertThat(final JsonArray actual) {
    return new JsonArrayAssert(actual);
  }

  /// protected to avoid direct instantiation but allowing subclassing.
  protected Assertions() {
    // empty
  }

}
