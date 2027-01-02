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

import static io.github.dan323.assertj.jakarta.json.api.AssertionStates.withStateOf;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeEqualToJson.shouldBeEqualToJson;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonBoolean.shouldBeJsonBoolean;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonNumber.shouldBeJsonNumber;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonObject.shouldBeJsonObject;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonString.shouldBeJsonString;
import static io.github.dan323.assertj.jakarta.json.error.ShouldBeJsonStructure.shouldBeJsonStructure;
import static io.github.dan323.assertj.jakarta.json.error.ShouldContainJsonKeys.shouldContainJsonKeys;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveJsonSize.shouldHaveJsonSize;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveJsonType.shouldHaveJsonType;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueAt.shouldHaveValueAt;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueType.shouldHaveValueType;
import static io.github.dan323.assertj.jakarta.json.error.ShouldNotContainJsonKeys.shouldNotContainJsonKeys;
import static io.github.dan323.assertj.jakarta.json.error.ShouldNotHaveValueAt.shouldNotHaveValueAt;
import static java.util.Objects.requireNonNull;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractBigDecimalAssert;
import org.assertj.core.api.AbstractStringAssert;
import org.assertj.core.api.BigDecimalAssert;
import org.assertj.core.api.StringAssert;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonException;
import jakarta.json.JsonNumber;
import jakarta.json.JsonObject;
import jakarta.json.JsonPointer;
import jakarta.json.JsonString;
import jakarta.json.JsonStructure;
import jakarta.json.JsonValue;
import jakarta.json.stream.JsonParser;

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

  /// Verifies that the actual [JsonValue] is a JSON string, whatever its value.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\",\"age\":36}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/name").isString();
  ///
  /// // this assertion fails
  /// assertThat(json).at("/age").isString();
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON string.
  /// @since 0.2.0
  public JsonValueAssert isString() {
    isNotNull();
    if (!(actual instanceof JsonString)) {
      throw assertionError(shouldBeJsonString(actual));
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
  /// @deprecated use `asString().isEqualTo(expected)` instead. It will be removed in 1.0.0.
  @Deprecated(since = "0.2.0")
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
  /// assertThat(json).at("/name").isString();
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
    if (!resolves(jsonPointer, structure)) {
      throw assertionError(shouldHaveValueAt(actual, pointer));
    }
    return withStateOf(info, new JsonValueAssert(jsonPointer.getValue(structure)));
  }

  /// Verifies that the actual [JsonValue] is a JSON number, whatever its value.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\",\"age\":36}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/age").isNumber();
  ///
  /// // this assertion fails
  /// assertThat(json).at("/name").isNumber();
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON number.
  /// @since 0.2.0
  public JsonValueAssert isNumber() {
    isNotNull();
    if (!(actual instanceof JsonNumber)) {
      throw assertionError(shouldBeJsonNumber(actual));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON number equal to the given one.
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not a JSON number equal to the given one.
  /// @deprecated use `asNumber().isEqualByComparingTo(String.valueOf(expected))` instead. It will be removed in 1.0.0.
  @Deprecated(since = "0.2.0")
  public JsonValueAssert isNumber(long expected) {
    return isNumber(BigDecimal.valueOf(expected));
  }

  /// Verifies that the actual [JsonValue] is a JSON number numerically equal to the given one, so that `1.0` is equal to `1`.
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `expected` is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not a JSON number equal to the given one.
  /// @deprecated use `asNumber().isEqualByComparingTo(expected)` instead. It will be removed in 1.0.0.
  @Deprecated(since = "0.2.0")
  public JsonValueAssert isNumber(BigDecimal expected) {
    requireNonNull(expected, "The expected number should not be null");
    isNotNull();
    if (!(actual instanceof JsonNumber number && number.bigDecimalValue().compareTo(expected) == 0)) {
      throw assertionError(shouldBeJsonNumber(actual, expected));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is the JSON literal `true`.
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not the JSON literal `true`.
  public JsonValueAssert isTrue() {
    isNotNull();
    if (!JsonValue.TRUE.equals(actual)) {
      throw assertionError(shouldHaveJsonType(actual, JsonValue.TRUE));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is the JSON literal `false`.
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not the JSON literal `false`.
  public JsonValueAssert isFalse() {
    isNotNull();
    if (!JsonValue.FALSE.equals(actual)) {
      throw assertionError(shouldHaveJsonType(actual, JsonValue.FALSE));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON boolean, either the literal `true` or `false`.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonObject json = Json.createReader(new StringReader("{\"active\":false,\"name\":\"Ada\"}")).readObject();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/active").isBoolean();
  ///
  /// // this assertion fails
  /// assertThat(json).at("/name").isBoolean();
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON boolean.
  /// @since 0.2.0
  public JsonValueAssert isBoolean() {
    isNotNull();
    if (!(JsonValue.TRUE.equals(actual) || JsonValue.FALSE.equals(actual))) {
      throw assertionError(shouldBeJsonBoolean(actual));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is the JSON literal `null`.
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not the JSON literal `null`.
  public JsonValueAssert isJsonNull() {
    isNotNull();
    if (!JsonValue.NULL.equals(actual)) {
      throw assertionError(shouldHaveJsonType(actual, JsonValue.NULL));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON object or array with the given number of entries or elements.
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not a JSON object or array of the given size.
  public JsonValueAssert hasSize(int expected) {
    isNotNull();
    int size;
    if (actual instanceof JsonObject object) {
      size = object.size();
    } else if (actual instanceof JsonArray array) {
      size = array.size();
    } else {
      throw assertionError(shouldBeJsonStructure(actual));
    }
    if (size != expected) {
      throw assertionError(shouldHaveJsonSize(actual, expected, size));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON object containing the given keys.
  ///
  /// @param keys the keys.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `keys` is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if is not a JSON object containing all the given keys.
  public JsonValueAssert containsKeys(String... keys) {
    requireNonNull(keys, "The expected keys should not be null");
    isNotNull();
    if (!(actual instanceof JsonObject object)) {
      throw assertionError(shouldBeJsonObject(actual));
    }
    Set<String> missing = new LinkedHashSet<>(List.of(keys));
    missing.removeAll(object.keySet());
    if (!missing.isEmpty()) {
      throw assertionError(shouldContainJsonKeys(actual, missing));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is a JSON object containing none of the given keys.
  /// A key whose value is the JSON literal `null` is present.
  /// If no keys are given, it passes for any JSON object.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\"}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).doesNotContainKeys("password", "token");
  ///
  /// // this assertion fails
  /// assertThat(json).doesNotContainKeys("name");
  /// ```
  ///
  /// @param keys the unexpected keys.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the keys are `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON object, or contains any of the given keys.
  /// @since 0.2.0
  public JsonValueAssert doesNotContainKeys(String... keys) {
    requireNonNull(keys, "The unexpected keys should not be null");
    isNotNull();
    if (!(actual instanceof JsonObject object)) {
      throw assertionError(shouldBeJsonObject(actual));
    }
    Set<String> found = new LinkedHashSet<>(List.of(keys));
    found.retainAll(object.keySet());
    if (!found.isEmpty()) {
      throw assertionError(shouldNotContainJsonKeys(actual, found));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] has no value at the given JSON Pointer.
  ///
  /// @param pointer the pointer.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `pointer` is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if has a value at the given pointer.
  public JsonValueAssert doesNotHaveValueAt(String pointer) {
    requireNonNull(pointer, "The JSON Pointer should not be null");
    isNotNull();
    if (!(actual instanceof JsonStructure structure)) {
      throw assertionError(shouldBeJsonStructure(actual));
    }
    if (resolves(Json.createPointer(pointer), structure)) {
      throw assertionError(shouldNotHaveValueAt(actual, pointer));
    }
    return myself;
  }

  /// Verifies that the actual [JsonValue] is equal to the given JSON document, ignoring whitespace and the order of object keys.
  /// Numbers are compared as by [jakarta.json.JsonNumber#equals(Object)].
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `expected` is `null`.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not equal to the given document.
  /// @throws JsonException if `expected` is not a single JSON document.
  public JsonValueAssert isEqualToJson(String expected) {
    requireNonNull(expected, "The expected JSON should not be null");
    isNotNull();
    JsonValue expectedValue;
    try (JsonParser parser = Json.createParser(new StringReader(expected))) {
      parser.next();
      expectedValue = parser.getValue();
      // throws a JsonParsingException if anything but whitespace follows the value
      parser.hasNext();
    }
    if (!expectedValue.equals(actual)) {
      throw assertionError(shouldBeEqualToJson(actual, expectedValue));
    }
    return myself;
  }

  private static boolean resolves(JsonPointer pointer, JsonStructure structure) {
    try {
      return pointer.containsValue(structure);
    } catch (JsonException e) {
      // thrown when an intermediate node of the pointer does not exist
      return false;
    }
  }

  /// Verifies that the actual [JsonValue] is a JSON string and returns `String` assertions on its content, without the
  /// quotes of the JSON text.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\",\"age\":36}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/name").asString().isEqualTo("Ada");
  ///
  /// // this assertion fails
  /// assertThat(json).at("/age").asString();
  /// ```
  ///
  /// @return assertions on the content of the string.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON string.
  @Override
  public AbstractStringAssert<?> asString() {
    isNotNull();
    if (!(actual instanceof JsonString string)) {
      throw assertionError(shouldHaveValueType(actual, JsonValue.ValueType.STRING));
    }
    return withStateOf(info, new StringAssert(string.getString()));
  }

  /// Verifies that the actual [JsonValue] is a JSON number and returns `BigDecimal` assertions on its value.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonValue json = Json.createReader(new StringReader("{\"name\":\"Ada\",\"age\":36}")).readValue();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/age").asNumber().isPositive();
  ///
  /// // this assertion fails
  /// assertThat(json).at("/name").asNumber();
  /// ```
  ///
  /// @return assertions on the value of the number.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON number.
  public AbstractBigDecimalAssert<?> asNumber() {
    isNotNull();
    if (!(actual instanceof JsonNumber number)) {
      throw assertionError(shouldHaveValueType(actual, JsonValue.ValueType.NUMBER));
    }
    return withStateOf(info, new BigDecimalAssert(number.bigDecimalValue()));
  }

  /// Verifies that the actual [JsonValue] is a JSON object and returns assertions for it.
  ///
  /// Example:
  ///
  /// ```java
  /// // this assertion succeeds
  /// assertThat(Json.createReader(new StringReader("{\"name\":\"Ada\"}")).readValue()).asJsonObject();
  ///
  /// // this assertion fails
  /// assertThat(Json.createReader(new StringReader("[1]")).readValue()).asJsonObject();
  /// ```
  ///
  /// @return a new assertion object for the JSON object.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON object.
  public JsonObjectAssert asJsonObject() {
    isNotNull();
    if (!(actual instanceof JsonObject object)) {
      throw assertionError(shouldHaveValueType(actual, JsonValue.ValueType.OBJECT));
    }
    return withStateOf(info, new JsonObjectAssert(object));
  }

  /// Verifies that the actual [JsonValue] is a JSON array and returns assertions for it.
  ///
  /// Example:
  ///
  /// ```java
  /// // this assertion succeeds
  /// assertThat(Json.createReader(new StringReader("[1]")).readValue()).asJsonArray();
  ///
  /// // this assertion fails
  /// assertThat(Json.createReader(new StringReader("{}")).readValue()).asJsonArray();
  /// ```
  ///
  /// @return a new assertion object for the JSON array.
  /// @throws AssertionError if the actual [JsonValue] is `null`.
  /// @throws AssertionError if the actual value is not a JSON array.
  public JsonArrayAssert asJsonArray() {
    isNotNull();
    if (!(actual instanceof JsonArray array)) {
      throw assertionError(shouldHaveValueType(actual, JsonValue.ValueType.ARRAY));
    }
    return withStateOf(info, new JsonArrayAssert(array));
  }

}
