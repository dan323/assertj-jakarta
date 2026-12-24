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

import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonString.shouldBeJsonString;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonStructure.shouldBeJsonStructure;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueAt.shouldHaveValueAt;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueType.shouldHaveValueType;
import static java.util.Objects.requireNonNull;

import org.assertj.core.api.AbstractAssert;

import jakarta.json.Json;
import jakarta.json.JsonPointer;
import jakarta.json.JsonString;
import jakarta.json.JsonStructure;
import jakarta.json.JsonValue;

/// Assertions for [JsonValue].
///
/// To create an instance of this class, invoke [Assertions#assertThat(JsonValue)].
///
/// @author dan323
public class JsonValueAssert extends AbstractAssert<JsonValueAssert, JsonValue> {

  /// Creates a new assertion for the given [JsonValue].
  ///
  /// @param actual the actual value
  protected JsonValueAssert(final JsonValue actual) {
    super(actual, JsonValueAssert.class);
  }

  /// Verifies that the actual [JsonValue] has the given type.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\"}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).hasValueType(ValueType.OBJECT);
  ///
  /// // this assertion fails
  /// assertThat(json).hasValueType(ValueType.ARRAY);
  /// ```
  ///
  /// @param type the expected type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the given type is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value has another type.
  public JsonValueAssert hasValueType(JsonValue.ValueType type) {
    requireNonNull(type, "The expected value type should not be null");
    isNotNull();
    if (actual.getValueType() != type) {
      throw assertionError(shouldHaveValueType(actual, type));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON string with the given content.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\"}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/name").isString("Ada");
  ///
  /// // this assertion fails
  /// assertThat(json).at("/name").isString("Bob");
  /// ```
  ///
  /// @param expected the expected content.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected content is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON string with the given content.
  public JsonValueAssert isString(String expected) {
    requireNonNull(expected, "The expected string should not be null");
    isNotNull();
    if (!(actual instanceof JsonString string && string.getString().equals(expected))) {
      throw assertionError(shouldBeJsonString(actual, expected));
    }
    return myself;
  }

  /// Navigates to the value referenced by a [JSON Pointer](https://www.rfc-editor.org/rfc/rfc6901).
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\"}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/name").isString("Ada");
  ///
  /// // this assertion fails
  /// assertThat(json).at("/address");
  /// ```
  ///
  /// @param pointer the JSON Pointer, such as `/address/city`.
  /// @return a new assertion object for the referenced value.
  /// @throws NullPointerException if the pointer is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is neither a JSON object nor a JSON array.
  /// @throws AssertionError if there is no value at the given pointer.
  public JsonValueAssert at(String pointer) {
    requireNonNull(pointer, "The JSON Pointer should not be null");
    isNotNull();
    if (!(actual instanceof JsonStructure structure)) {
      throw assertionError(shouldBeJsonStructure(actual));
    }
    JsonPointer jsonPointer = Json.createPointer(pointer);
    if (!jsonPointer.containsValue(structure)) {
      throw assertionError(shouldHaveValueAt(actual, pointer));
    }
    return new JsonValueAssert(jsonPointer.getValue(structure));
  }

}
