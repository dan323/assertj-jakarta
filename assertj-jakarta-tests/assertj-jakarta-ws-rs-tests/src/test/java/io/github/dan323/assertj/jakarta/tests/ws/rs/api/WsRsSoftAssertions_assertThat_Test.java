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

import static org.assertj.core.api.BDDAssertions.then;

import java.util.List;

import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Test;

import io.github.dan323.assertj.jakarta.ws.rs.api.WsRsSoftAssertions;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;

class WsRsSoftAssertions_assertThat_Test {

  private static final GenericType<List<String>> NAMES = new GenericType<>() {};

  @Test
  void should_collect_the_failures_after_navigating() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.ok("Ada").build()).entity(String.class).isEqualTo("a").isEqualTo("b");
    softly.assertThat(Response.ok(List.of("Ada")).build()).entity(NAMES).isNull();
    softly.assertThat(Response.ok("Ada").build()).entity(String.class, InstanceOfAssertFactories.STRING).startsWith("G");
    softly.assertThat(Response.ok(List.of("Ada")).build()).entity(NAMES, InstanceOfAssertFactories.list(String.class))
          .hasSize(3).contains("Grace");
    softly.assertThat(new NotFoundException()).response().hasStatus(200).hasEntity();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(8);
  }

  @Test
  void should_report_one_failure_without_an_entity() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.noContent().build()).entity(String.class).isEqualTo("a");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_without_a_generic_entity() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.noContent().build()).entity(NAMES).isEqualTo(List.of("a"));
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_an_entity_of_another_type() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.ok(1).build()).entity(String.class, InstanceOfAssertFactories.STRING).startsWith("a");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_if_the_factory_does_not_accept_the_entity() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.ok("Ada").build()).entity(String.class, InstanceOfAssertFactories.INTEGER).isZero()
          .isPositive();
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_without_a_list_entity() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat(Response.noContent().build()).entity(NAMES, InstanceOfAssertFactories.list(String.class)).hasSize(1)
          .contains("a");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

  @Test
  void should_report_one_failure_for_a_null_exception() {
    // GIVEN
    var softly = new WsRsSoftAssertions();
    // WHEN
    softly.assertThat((WebApplicationException) null).response().hasStatus(200).entity(String.class).isEqualTo("a");
    // THEN
    then(softly.assertionErrorsCollected()).hasSize(1);
  }

}
