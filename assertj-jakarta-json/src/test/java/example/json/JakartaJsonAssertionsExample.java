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
package example.json;

// @formatter:off

// tag::imports[]
import static org.assertj.core.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.json.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.json.api.InstanceOfAssertFactories.JSON_VALUE;
import io.github.dan323.assertj.jakarta.json.api.JsonSoftAssertions;
// end::imports[]

import java.io.StringReader;
import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonValue;

// not run by the build (class name does not match *Test)
class JakartaJsonAssertionsExample {

  @Test
  void values() {
    // tag::values[]
    JsonObject user = Json.createObjectBuilder()
                          .add("name", "Ada")
                          .add("address", Json.createObjectBuilder().add("city", "London"))
                          .build();

    assertThat(user).hasValueType(JsonValue.ValueType.OBJECT);
    assertThat(user).at("/address/city").isString("London");
    // end::values[]
  }

  @Test
  void moreValues() {
    // tag::more-values[]
    JsonValue profile = Json.createReader(new StringReader("""
        {"name": "Ada", "age": 36, "score": 9.5, "tags": ["a", "b"],
         "trueField": true, "falseField": false, "nullField": null}""")).readValue();

    assertThat(profile).at("/age").isNumber(36);
    assertThat(profile).at("/age").asNumber().isPositive();
    assertThat(profile).at("/name").asString().startsWith("A");
    assertThat(profile).at("/score").isNumber(new BigDecimal("9.5"));
    assertThat(profile).at("/trueField").isTrue();
    assertThat(profile).at("/falseField").isFalse();
    assertThat(profile).at("/nullField").isJsonNull();
    assertThat(profile).at("/tags").hasSize(2);
    assertThat(profile).containsKeys("name", "age");
    assertThat(profile).doesNotHaveValueAt("/password");
    assertThat(profile).at("/tags").isEqualToJson("[\"a\", \"b\"]");
    // end::more-values[]
  }

  @Test
  void objectsAndArrays() {
    // tag::structures[]
    JsonObject user = Json.createObjectBuilder()
                          .add("name", "Ada")
                          .add("languages", Json.createArrayBuilder().add("Java").add("Ada"))
                          .build();

    // all the Map assertions are available on a JSON object
    assertThat(user).containsOnlyKeys("name", "languages");

    // all the List assertions are available on a JSON array
    assertThat(user).at("/languages")
                    .asJsonArray()
                    .hasSize(2)
                    .first().isString("Java");
    // end::structures[]
  }

  @Test
  void factory() {
    // tag::factory[]
    Object actual = Json.createValue("Ada");

    assertThat(actual).asInstanceOf(JSON_VALUE)
                      .isString("Ada");
    // end::factory[]
  }

  @Test
  void softAssertions() {
    // tag::soft[]
    var user = Json.createObjectBuilder().add("name", "Ada").add("age", 36).build();

    JsonSoftAssertions.assertSoftly(softly -> {
      softly.assertThat(user).at("/name").isString("Ada");
      softly.assertThat(user).at("/age").isNumber(36);
    });
    // end::soft[]
  }

}
// @formatter:on
