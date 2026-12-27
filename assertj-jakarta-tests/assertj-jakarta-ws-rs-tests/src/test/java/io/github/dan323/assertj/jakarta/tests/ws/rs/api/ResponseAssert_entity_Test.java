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
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveEntity.shouldHaveEntity;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveEntityOfType.shouldHaveEntityOfType;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.api.BDDAssertions.thenNullPointerException;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;

import org.assertj.core.api.InstanceOfAssertFactories;
import org.assertj.core.presentation.HexadecimalRepresentation;
import org.junit.jupiter.api.Test;

import com.sun.net.httpserver.HttpServer;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.Response;

class ResponseAssert_entity_Test {

  private static final GenericType<List<String>> NAMES = new GenericType<>() {};

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(String.class));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_no_entity() {
    // GIVEN
    Response actual = Response.noContent().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(String.class));
    // THEN
    then(assertionError).hasMessage(shouldHaveEntity(actual).create());
  }

  @Test
  void should_fail_if_built_entity_has_another_type() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(Integer.class));
    // THEN
    then(assertionError).hasMessage(shouldHaveEntityOfType(actual, Integer.class).create());
  }

  @Test
  void should_pass_if_built_entity_has_the_type() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN/THEN
    assertThat(actual).entity(String.class).isEqualTo("Ada");
  }

  @Test
  void should_pass_by_reading_an_entity_received_by_a_client() throws IOException {
    // GIVEN
    var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext("/", exchange -> {
      var body = "Ada".getBytes(StandardCharsets.UTF_8);
      exchange.getResponseHeaders().add("Content-Type", "text/plain");
      exchange.sendResponseHeaders(200, body.length);
      exchange.getResponseBody().write(body);
      exchange.close();
    });
    server.start();
    try (var client = ClientBuilder.newClient();
        var actual = client.target("http://127.0.0.1:" + server.getAddress().getPort()).request().get()) {
      actual.bufferEntity();
      // WHEN/THEN
      assertThat(actual).entity(String.class).isEqualTo("Ada");
      assertThat(actual).entity(new GenericType<String>() {}).isEqualTo("Ada");
    } finally {
      server.stop(0);
    }
  }

  @Test
  void should_fail_if_actual_is_null_with_a_generic_type() {
    // GIVEN
    Response actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(NAMES));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_actual_has_no_entity_with_a_generic_type() {
    // GIVEN
    Response actual = Response.noContent().build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(NAMES));
    // THEN
    then(assertionError).hasMessage(shouldHaveEntity(actual).create());
  }

  @Test
  void should_fail_if_built_entity_has_another_raw_type() {
    // GIVEN
    Response actual = Response.ok(Set.of("Ada")).build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).entity(NAMES));
    // THEN
    then(assertionError).hasMessage(shouldHaveEntityOfType(actual, NAMES).create())
                        .hasMessageContaining("java.util.List<java.lang.String>");
  }

  @Test
  void should_pass_if_built_entity_has_the_raw_type() {
    // GIVEN
    Response actual = Response.ok(List.of("Ada")).build();
    // WHEN/THEN
    assertThat(actual).entity(NAMES).isEqualTo(List.of("Ada"));
  }

  @Test
  void should_return_the_assertions_of_the_factory() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN/THEN
    assertThat(actual).entity(String.class, InstanceOfAssertFactories.STRING).startsWith("A");
  }

  @Test
  void should_return_the_assertions_of_the_factory_with_a_generic_type() {
    // GIVEN
    Response actual = Response.ok(List.of("Ada", "Grace")).build();
    // WHEN/THEN
    assertThat(actual).entity(NAMES, InstanceOfAssertFactories.list(String.class)).containsExactly("Ada", "Grace");
  }

  @Test
  void should_fail_if_the_factory_does_not_accept_the_entity() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).as("name")
                                                                      .entity(String.class, InstanceOfAssertFactories.INTEGER));
    // THEN
    then(assertionError).hasMessageContaining("[name]").hasMessageContaining("java.lang.Integer");
  }

  @Test
  void should_throw_if_the_type_or_the_factory_is_null() {
    // GIVEN
    var actual = assertThat(Response.ok("Ada").build());
    // WHEN/THEN
    thenNullPointerException().isThrownBy(() -> actual.entity((GenericType<String>) null));
    thenNullPointerException().isThrownBy(() -> actual.entity(String.class, null));
    thenNullPointerException().isThrownBy(() -> actual.entity(NAMES, null));
  }

  @Test
  void should_keep_the_state_with_a_factory() {
    // GIVEN
    var representation = new HexadecimalRepresentation();
    var actual = assertThat(Response.ok("Ada").build()).as("state").withRepresentation(representation)
                                                       .overridingErrorMessage("custom");
    // WHEN
    var result = actual.entity(String.class, InstanceOfAssertFactories.STRING);
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state");
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
    then(result.getWritableAssertionInfo().overridingErrorMessage()).isEqualTo("custom");
  }

  @Test
  void should_keep_the_description_as_is() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN
    var result = assertThat(actual).as("state %s", "%n").entity(String.class);
    // THEN
    then(result.getWritableAssertionInfo().descriptionText()).isEqualTo("state %n");
  }

  @Test
  void should_keep_the_representation() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    var representation = new HexadecimalRepresentation();
    // WHEN
    var result = assertThat(actual).withRepresentation(representation).entity(String.class);
    // THEN
    then(result.getWritableAssertionInfo().representation()).isSameAs(representation);
  }

  @Test
  void should_keep_the_overriding_error_message() {
    // GIVEN
    Response actual = Response.ok("Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).overridingErrorMessage("custom").entity(String.class)
                                                                      .isNull());
    // THEN
    then(assertionError).hasMessage("custom");
  }

}
