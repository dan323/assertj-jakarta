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

import org.assertj.core.api.InstanceOfAssertFactory;

import jakarta.json.JsonArray;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

/// [InstanceOfAssertFactory] instances for Jakarta JSON Processing types.
///
/// @author dan323
/// @see org.assertj.core.api.InstanceOfAssertFactories
public interface InstanceOfAssertFactories {

  /// [InstanceOfAssertFactory] for a [JsonValue].
  InstanceOfAssertFactory<JsonValue, JsonValueAssert> JSON_VALUE = new InstanceOfAssertFactory<>(JsonValue.class,
                                                                                                 Assertions::assertThat);

  /// [InstanceOfAssertFactory] for a [JsonObject].
  InstanceOfAssertFactory<JsonObject, JsonObjectAssert> JSON_OBJECT = new InstanceOfAssertFactory<>(JsonObject.class,
                                                                                                    Assertions::assertThat);

  /// [InstanceOfAssertFactory] for a [JsonArray].
  InstanceOfAssertFactory<JsonArray, JsonArrayAssert> JSON_ARRAY = new InstanceOfAssertFactory<>(JsonArray.class,
                                                                                                 Assertions::assertThat);

}
