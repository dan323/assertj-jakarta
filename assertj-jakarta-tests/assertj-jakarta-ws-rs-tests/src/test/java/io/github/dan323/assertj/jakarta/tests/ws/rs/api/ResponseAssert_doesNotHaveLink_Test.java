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
import static io.github.dan323.assertj.jakarta.ws.rs.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldNotHaveLink.shouldNotHaveLink;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.Response;

class ResponseAssert_doesNotHaveLink_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveLink("next"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_the_link() {
    // GIVEN
    Response actual = Response.ok().link("https://example.org/2", "next").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).doesNotHaveLink("next"));
    // THEN
    then(assertionError).hasMessage(shouldNotHaveLink(actual, "next").create());
  }

  @Test
  void should_pass_if_actual_does_not_have_the_link() {
    // GIVEN
    Response actual = Response.ok().link("https://example.org/2", "next").build();
    // WHEN/THEN
    assertThat(actual).doesNotHaveLink("previous");
  }

  @Test
  void should_fail_if_relation_is_null() {
    // GIVEN
    Response actual = Response.ok().link("https://example.org/2", "next").build();
    // WHEN
    var thrown = catchThrowable(() -> assertThat(actual).doesNotHaveLink(null));
    // THEN
    then(thrown).isInstanceOf(NullPointerException.class).hasMessage("The link relation should not be null");
  }

}
