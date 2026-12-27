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
package example.wsrs;

// @formatter:off

// tag::imports[]
import static org.assertj.core.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.ws.rs.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.ws.rs.api.InstanceOfAssertFactories.RESPONSE;
import static org.assertj.core.api.InstanceOfAssertFactories.list;
import io.github.dan323.assertj.jakarta.ws.rs.api.WsRsSoftAssertions;
// end::imports[]

import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.Test;

import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;

// not run by the build (class name does not match *Test)
class JakartaWsRsAssertionsExample {

  @Test
  void response() {
    // tag::response[]
    Response response = Response.ok()
                                .type(MediaType.APPLICATION_JSON_TYPE)
                                .header("X-Id", "42")
                                .build();

    assertThat(response).hasStatus(Response.Status.OK)
                        .hasMediaType(MediaType.APPLICATION_JSON_TYPE)
                        .hasHeader("X-Id", "42");
    // end::response[]
  }

  @Test
  void moreResponse() {
    // tag::more-response[]
    Response created = Response.created(URI.create("https://example.org/users/1"))
                               .cookie(new NewCookie.Builder("session").value("abc").build())
                               .link("https://example.org/users/2", "next")
                               .header("X-Id", "42")
                               .build();

    assertThat(created).isSuccessful()
                       .hasHeader("X-Id")
                       .doesNotHaveHeader("X-Other")
                       .hasLocation(URI.create("https://example.org/users/1"))
                       .hasCookie("session", "abc")
                       .hasLink("next")
                       .hasNoEntity();

    assertThat(Response.status(302).build()).isRedirection();
    assertThat(Response.status(404).build()).isClientError();
    assertThat(Response.serverError().build()).isServerError();
    // end::more-response[]
  }

  @Test
  void entity() {
    // tag::entity[]
    Response response = Response.ok("Ada").build();

    assertThat(response).hasEntity()
                        .entity(String.class)
                        .isEqualTo("Ada");
    // end::entity[]
  }

  record User(String name) {}

  @Test
  void genericEntity() {
    // tag::generic-entity[]
    Response response = Response.ok(List.of(new User("Ada"), new User("Grace"))).build();

    assertThat(response).entity(new GenericType<List<User>>() {}, list(User.class))
                        .extracting(User::name)
                        .containsExactly("Ada", "Grace");
    // end::generic-entity[]
  }

  @Test
  void webApplicationException() {
    // tag::web-application-exception[]
    NotFoundException exception = new NotFoundException("No such user");

    assertThat(exception).hasMessage("No such user")
                         .response()
                         .hasStatus(Response.Status.NOT_FOUND);
    // end::web-application-exception[]
  }

  @Test
  void factory() {
    // tag::factory[]
    Object actual = Response.noContent().build();

    assertThat(actual).asInstanceOf(RESPONSE)
                      .hasStatus(204);
    // end::factory[]
  }

  @Test
  void softAssertions() {
    // tag::soft[]
    Response response = Response.ok("Ada").build();

    WsRsSoftAssertions.assertSoftly(softly -> {
      softly.assertThat(response).hasStatus(200);
      softly.assertThat(response).entity(String.class).isEqualTo("Ada");
    });
    // end::soft[]
  }

}
// @formatter:on
