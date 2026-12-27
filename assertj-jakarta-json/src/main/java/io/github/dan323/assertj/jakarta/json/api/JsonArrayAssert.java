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

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractListAssert;

import jakarta.json.Json;
import jakarta.json.JsonArray;
import jakarta.json.JsonPointer;
import jakarta.json.JsonValue;

/// Assertions for [JsonArray], including all the assertions available for a [List].
/// The assertions on a single element, such as [#first()], are [JsonValueAssert]s.
///
/// To create an instance of this class, invoke [Assertions#assertThat(JsonArray)].
///
/// @author dan323
public class JsonArrayAssert extends AbstractListAssert<JsonArrayAssert, List<? extends JsonValue>, JsonValue, JsonValueAssert> {

  /// Creates a new assertion for the given JSON values.
  ///
  /// @param actual the actual value
  public JsonArrayAssert(final List<? extends JsonValue> actual) {
    super(actual, JsonArrayAssert.class);
  }

  /// Navigates to the value referenced by a [JSON Pointer](https://www.rfc-editor.org/rfc/rfc6901).
  ///
  /// Example:
  ///
  /// ```java
  /// JsonArray json = Json.createArrayBuilder().add("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).at("/0");
  ///
  /// // this assertion fails
  /// assertThat(json).at("/1");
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
      JsonArray array = toJsonArray();
      JsonPointer jsonPointer = Json.createPointer(pointer);
      if (!jsonPointer.containsValue(array)) {
        throw assertionError(shouldHaveValueAt(array, pointer));
      }
      return withStateOf(info, new JsonValueAssert(jsonPointer.getValue(array)));
    }, () -> new JsonValueAssert(null));
  }

  /// Verifies that the actual value has the given type.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonArray json = Json.createArrayBuilder().add("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).hasValueType(ValueType.ARRAY);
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
  public JsonArrayAssert hasValueType(JsonValue.ValueType type) {
    isNotNull();
    asValue().hasValueType(type);
    return myself;
  }

  /// Verifies that there is no value at the given JSON Pointer.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonArray json = Json.createArrayBuilder().add("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).doesNotHaveValueAt("/5");
  ///
  /// // this assertion fails
  /// assertThat(json).doesNotHaveValueAt("/0");
  /// ```
  ///
  /// @param pointer the JSON Pointer.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the argument is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if there is a value at the given pointer.
  public JsonArrayAssert doesNotHaveValueAt(String pointer) {
    isNotNull();
    asValue().doesNotHaveValueAt(pointer);
    return myself;
  }

  /// Verifies that the actual value is equal to the given JSON document.
  ///
  /// Example:
  ///
  /// ```java
  /// JsonArray json = Json.createArrayBuilder().add("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(json).isEqualToJson("[\"Ada\"]");
  ///
  /// // this assertion fails
  /// assertThat(json).isEqualToJson("[]");
  /// ```
  ///
  /// @param expected the expected JSON document.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the argument is `null`.
  /// @throws AssertionError if the actual value is `null`.
  /// @throws AssertionError if the actual value is different.
  public JsonArrayAssert isEqualToJson(String expected) {
    isNotNull();
    asValue().isEqualToJson(expected);
    return myself;
  }

  private JsonValueAssert asValue() {
    return withStateOf(info, new JsonValueAssert(toJsonArray()));
  }

  @Override
  protected JsonValueAssert toAssert(JsonValue value, String description) {
    return getForProxy(new JsonValueAssert(value)).as(description);
  }

  @Override
  protected JsonArrayAssert newAbstractIterableAssert(Iterable<? extends JsonValue> iterable) {
    List<JsonValue> values = new ArrayList<>();
    iterable.forEach(values::add);
    return new JsonArrayAssert(values);
  }

  // assertj-core passes these on in arrays of Object, which soft assertions cannot cast to the element type
  @Override
  public JsonArrayAssert containsExactlyElementsOf(Iterable<? extends JsonValue> iterable) {
    return containsExactly(toTypedArray(iterable));
  }

  @Override
  public JsonArrayAssert containsExactlyInAnyOrderElementsOf(Iterable<? extends JsonValue> iterable) {
    return containsExactlyInAnyOrder(toTypedArray(iterable));
  }

  @Override
  public JsonArrayAssert containsOnlyElementsOf(Iterable<? extends JsonValue> iterable) {
    return containsOnly(toTypedArray(iterable));
  }

  @Override
  public JsonArrayAssert hasSameElementsAs(Iterable<? extends JsonValue> iterable) {
    return containsOnly(toTypedArray(iterable));
  }

  @Override
  public JsonArrayAssert containsOnlyOnceElementsOf(Iterable<? extends JsonValue> iterable) {
    return containsOnlyOnce(toTypedArray(iterable));
  }

  @Override
  public JsonArrayAssert containsAnyElementsOf(Iterable<? extends JsonValue> iterable) {
    return containsAnyOf(toTypedArray(iterable));
  }

  private JsonValue[] toTypedArray(Iterable<? extends JsonValue> iterable) {
    requireNonNull(iterable, "The iterable to compare actual with should not be null");
    var elements = new ArrayList<JsonValue>();
    iterable.forEach(elements::add);
    return elements.toArray(JsonValue[]::new);
  }

  // filtering methods produce plain lists, which JSON Pointer cannot navigate
  private JsonArray toJsonArray() {
    if (actual instanceof JsonArray array) {
      return array;
    }
    var builder = Json.createArrayBuilder();
    actual.forEach(builder::add);
    return builder.build();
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
