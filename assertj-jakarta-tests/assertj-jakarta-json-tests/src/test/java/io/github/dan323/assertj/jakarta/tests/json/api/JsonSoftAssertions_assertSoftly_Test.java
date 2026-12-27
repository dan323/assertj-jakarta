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
package io.github.dan323.assertj.jakarta.tests.json.api;

import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.json.api.JsonSoftAssertions;
import jakarta.json.Json;

class JsonSoftAssertions_assertSoftly_Test {

  @Test
  void should_report_all_the_failures_together() {
    // WHEN
    var assertionError = expectAssertionError(() -> JsonSoftAssertions.assertSoftly(softly -> {
      softly.assertThat(Json.createObjectBuilder().add("name", "Ada").build()).at("/name").isString("Bob");
      softly.assertThat(Json.createArrayBuilder().add(1).build()).at("/0").isNumber(2);
    }));
    // THEN
    then(assertionError).hasMessageContaining("2 failures");
  }

}
