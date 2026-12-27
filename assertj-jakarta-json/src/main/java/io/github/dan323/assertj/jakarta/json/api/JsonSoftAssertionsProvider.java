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

import java.util.List;

import org.assertj.core.api.SoftAssertionsProvider;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

/// Soft `assertThat` entry points of AssertJ Jakarta JSON Processing.
///
/// Implement it, together with the providers of other modules, to have all the soft assertions in one class.
///
/// @author dan323
public interface JsonSoftAssertionsProvider extends SoftAssertionsProvider {

  /// Creates soft assertions for the given value.
  ///
  /// @param actual the actual value.
  /// @return the soft [JsonValueAssert].
  default JsonValueAssert assertThat(final JsonValue actual) {
    return proxy(JsonValueAssert.class, JsonValue.class, actual);
  }

  /// Creates soft assertions for the given value.
  ///
  /// @param actual the actual value.
  /// @return the soft [JsonObjectAssert].
  default JsonObjectAssert assertThat(final JsonObject actual) {
    return proxy(JsonObjectAssert.class, JsonObject.class, actual);
  }

  /// Creates soft assertions for the given value.
  ///
  /// @param actual the actual value.
  /// @return the soft [JsonArrayAssert].
  @SuppressWarnings("unchecked") // the constructor takes a list
  default JsonArrayAssert assertThat(final JsonArray actual) {
    return proxy(JsonArrayAssert.class, (Class) List.class, actual);
  }

}
