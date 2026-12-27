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
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueAt.shouldHaveValueAt;
import static java.util.Objects.requireNonNull;

import java.util.function.Supplier;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractMapAssert;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonPointer;
import jakarta.json.JsonValue;

/// Assertions for [JsonObject], including all the assertions available for a [java.util.Map].
///
/// To create an instance of this class, invoke [Assertions#assertThat(JsonObject)].
///
/// @author dan323
public class JsonObjectAssert extends AbstractMapAssert<JsonObjectAssert, JsonObject, String, JsonValue> {

  /// Creates a new assertion for the given [JsonObject].
  ///
  /// @param actual the actual value
  public JsonObjectAssert(final JsonObject actual) {
    super(actual, JsonObjectAssert.class);
  }

  /// Navigates to the value referenced by a [JSON Pointer](https://www.rfc-editor.org/rfc/rfc6901).
  ///
  /// Example:
  ///
  /// ```java
  /// JsonObject json = Json.createObjectBuilder().add("name", "Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/name");
  ///
  /// // this assertion fails
  /// assertThat(json).at("/address");
  /// ```
  ///
  /// @param pointer the JSON Pointer.
  /// @return a new assertion object for the referenced value.
  /// @throws NullPointerException if the pointer is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if there is no value at the given pointer.
  public final JsonValueAssert at(String pointer) {
    requireNonNull(pointer, "The JSON Pointer should not be null");
    return navigate(() -> {
      isNotNull();
      JsonPointer jsonPointer = Json.createPointer(pointer);
      if (!jsonPointer.containsValue(actual)) {
        throw assertionError(shouldHaveValueAt(actual, pointer));
      }
      return withStateOf(info, new JsonValueAssert(jsonPointer.getValue(actual)));
    }, () -> new JsonValueAssert(null));
  }

  /// Verifies that the actual value has the given type.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonObject json = Json.createObjectBuilder().add("name", "Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).hasValueType(ValueType.OBJECT);
  ///
  /// // this assertion fails
  /// assertThat(json).hasValueType(ValueType.STRING);
  /// ```
  ///
  /// @param type the expected type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the argument is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if the actual value has another type.
  public JsonObjectAssert hasValueType(JsonValue.ValueType type) {
    isNotNull();
    asValue().hasValueType(type);
    return myself;
  }

  /// Verifies that there is no value at the given JSON Pointer.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonObject json = Json.createObjectBuilder().add("name", "Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).doesNotHaveValueAt("/missing");
  ///
  /// // this assertion fails
  /// assertThat(json).doesNotHaveValueAt("/name");
  /// ```
  ///
  /// @param pointer the JSON Pointer.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the argument is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if there is a value at the given pointer.
  public JsonObjectAssert doesNotHaveValueAt(String pointer) {
    isNotNull();
    asValue().doesNotHaveValueAt(pointer);
    return myself;
  }

  /// Verifies that the actual value is equal to the given JSON document.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonObject json = Json.createObjectBuilder().add("name", "Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).isEqualToJson("{\"name\":\"Ada\"}");
  ///
  /// // this assertion fails
  /// assertThat(json).isEqualToJson("{}");
  /// ```
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the argument is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if the actual value is different.
  public JsonObjectAssert isEqualToJson(String expected) {
    isNotNull();
    asValue().isEqualToJson(expected);
    return myself;
  }

  private JsonValueAssert asValue() {
    return withStateOf(info, new JsonValueAssert(actual));
  }

  // assertj-core passes these on in arrays of Object, which soft assertions cannot cast to the element type
  @Override
  public JsonObjectAssert containsKey(String key) {
    return containsKeys(key);
  }

  @Override
  public JsonObjectAssert doesNotContainKey(String key) {
    return doesNotContainKeys(key);
  }

  /// Runs the checks of a navigation. Soft assertions intercept this method to collect their failure.
  ///
  /// @param check the checks and the navigation.
  protected void checkNavigation(Runnable check) {
    check.run();
  }

  /// Returns the assertions navigated to. Soft assertions intercept this method, named as `assertj-core` requires, to
  /// make them soft.
  ///
  /// @param <A> the type of the assertions
  /// @param assertion the assertions navigated to.
  /// @return the assertions.
  protected <A extends AbstractAssert<?, ?>> A getForProxy(A assertion) {
    return assertion;
  }

  private <A extends AbstractAssert<?, ?>> A navigate(Supplier<A> navigation, Supplier<A> deadEnd) {
    return SoftNavigation.navigate(this::checkNavigation, this::getForProxy, navigation, deadEnd);
  }

}
