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
package io.github.dan323.assertj.jakarta.tests.ws.rs.api;

import static io.github.dan323.assertj.jakarta.tests.ws.rs.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.ws.rs.api.WsRsSoftAssertions;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;

class WsRsSoftAssertions_assertSoftly_Test {

  @Test
  void should_report_all_the_failures_together() {
    // WHEN
    var assertionError = expectAssertionError(() -> WsRsSoftAssertions.assertSoftly(softly -> {
      softly.assertThat(Response.ok("Ada").build()).entity(String.class).isEqualTo("Bob");
      softly.assertThat(new NotFoundException()).response().hasStatus(200);
    }));
    // THEN
    then(assertionError).hasMessageContaining("2 failures");
  }

}
