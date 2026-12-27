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
package io.github.dan323.assertj.jakarta.ws.rs.api;

import static io.github.dan323.assertj.jakarta.ws.rs.api.AssertionStates.withStateOf;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldContainHeader.shouldContainHeader;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveCookie.shouldHaveCookie;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveEntity.shouldHaveEntity;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveEntityOfType.shouldHaveEntityOfType;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveHeader.shouldHaveHeader;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveLink.shouldHaveLink;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveLocation.shouldHaveLocation;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveMediaType.shouldHaveMediaType;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveNoEntity.shouldHaveNoEntity;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveStatus.shouldHaveStatus;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldHaveStatusFamily.shouldHaveStatusFamily;
import static io.github.dan323.assertj.jakarta.ws.rs.error.ShouldNotHaveHeader.shouldNotHaveHeader;
import static java.util.Objects.requireNonNull;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.InstanceOfAssertFactory;
import org.assertj.core.api.ObjectAssert;

import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;

/// Assertions for [Response].
///
/// To create an instance of this class, invoke [Assertions#assertThat(Response)].
///
/// @author dan323
public class ResponseAssert extends AbstractAssert<ResponseAssert, Response> {

  /// Creates a new assertion for the given [Response].
  ///
  /// @param actual the actual value
  public ResponseAssert(final Response actual) {
    super(actual, ResponseAssert.class);
  }

  /// Verifies that the actual [Response] has the given status.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasStatus(200);
  ///
  /// // this assertion fails
  /// assertThat(response).hasStatus(404);
  /// ```
  ///
  /// @param status the expected status code.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual status is different.
  public ResponseAssert hasStatus(int status) {
    isNotNull();
    if (actual.getStatus() != status) {
      throw assertionError(shouldHaveStatus(actual, status));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has the given status.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasStatus(Response.Status.OK);
  ///
  /// // this assertion fails
  /// assertThat(response).hasStatus(Response.Status.NOT_FOUND);
  /// ```
  ///
  /// @param status the expected status.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the given status is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual status is different.
  public ResponseAssert hasStatus(Response.Status status) {
    requireNonNull(status, "The expected status should not be null");
    return hasStatus(status.getStatusCode());
  }

  /// Verifies that the actual [Response] has the given media type, ignoring parameters such as `charset`.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasMediaType(MediaType.APPLICATION_JSON_TYPE);
  ///
  /// // this assertion fails
  /// assertThat(response).hasMediaType(MediaType.TEXT_PLAIN_TYPE);
  /// ```
  ///
  /// @param expected the expected media type.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected media type is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual media type is absent or different.
  public ResponseAssert hasMediaType(MediaType expected) {
    requireNonNull(expected, "The expected media type should not be null");
    isNotNull();
    MediaType mediaType = actual.getMediaType();
    if (mediaType == null || !mediaType.getType().equalsIgnoreCase(expected.getType())
        || !mediaType.getSubtype().equalsIgnoreCase(expected.getSubtype())) {
      throw assertionError(shouldHaveMediaType(actual, expected));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has a header with the given value among its values.
  /// The case of the header name is ignored.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok().type(MediaType.APPLICATION_JSON_TYPE).header("X-Id", "42").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).hasHeader("X-Id", "42");
  ///
  /// // this assertion fails
  /// assertThat(response).hasHeader("X-Id", "7");
  /// ```
  ///
  /// @param name the header name.
  /// @param value the expected value.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the name or the value is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the header is absent or does not have the given value.
  public ResponseAssert hasHeader(String name, String value) {
    requireNonNull(name, "The header name should not be null");
    requireNonNull(value, "The header value should not be null");
    isNotNull();
    List<String> values = headerValues(name);
    if (values == null || !values.contains(value)) {
      throw assertionError(shouldHaveHeader(actual, name, value, values));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has a status which is successful (2xx).
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the status is not successful (2xx).
  public ResponseAssert isSuccessful() {
    return hasStatusFamily(Response.Status.Family.SUCCESSFUL);
  }

  /// Verifies that the actual [Response] has a status which is a redirection (3xx).
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the status is not a redirection (3xx).
  public ResponseAssert isRedirection() {
    return hasStatusFamily(Response.Status.Family.REDIRECTION);
  }

  /// Verifies that the actual [Response] has a status which is a client error (4xx).
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the status is not a client error (4xx).
  public ResponseAssert isClientError() {
    return hasStatusFamily(Response.Status.Family.CLIENT_ERROR);
  }

  /// Verifies that the actual [Response] has a status which is a server error (5xx).
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the status is not a server error (5xx).
  public ResponseAssert isServerError() {
    return hasStatusFamily(Response.Status.Family.SERVER_ERROR);
  }

  /// Verifies that the actual [Response] has the given header, whatever its value.
  /// The case of the header name is ignored.
  ///
  /// @param name the name.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `name` is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the header is absent.
  public ResponseAssert hasHeader(String name) {
    requireNonNull(name, "The header name should not be null");
    isNotNull();
    if (headerValues(name) == null) {
      throw assertionError(shouldContainHeader(actual, name));
    }
    return myself;
  }

  /// Verifies that the actual [Response] does not have the given header.
  /// The case of the header name is ignored.
  ///
  /// @param name the name.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `name` is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the header is present.
  public ResponseAssert doesNotHaveHeader(String name) {
    requireNonNull(name, "The header name should not be null");
    isNotNull();
    if (headerValues(name) != null) {
      throw assertionError(shouldNotHaveHeader(actual, name));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has the given `Location`.
  ///
  /// @param location the location.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `location` is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the location is absent or different.
  public ResponseAssert hasLocation(URI location) {
    requireNonNull(location, "The expected location should not be null");
    isNotNull();
    if (!location.equals(actual.getLocation())) {
      throw assertionError(shouldHaveLocation(actual, location));
    }
    return myself;
  }

  /// Verifies that the actual [Response] sets a cookie with the given name and value.
  ///
  /// @param name the name.
  /// @param value the value.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `name` is `null`.
  /// @throws NullPointerException if `value` is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the cookie is absent or has another value.
  public ResponseAssert hasCookie(String name, String value) {
    requireNonNull(name, "The cookie name should not be null");
    requireNonNull(value, "The cookie value should not be null");
    isNotNull();
    NewCookie cookie = actual.getCookies().get(name);
    if (cookie == null || !value.equals(cookie.getValue())) {
      throw assertionError(shouldHaveCookie(actual, name, value));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has no entity.
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the response has an entity.
  public ResponseAssert hasNoEntity() {
    isNotNull();
    if (actual.hasEntity()) {
      throw assertionError(shouldHaveNoEntity(actual));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has a link with the given relation.
  ///
  /// @param relation the relation.
  /// @return `this` assertion object.
  /// @throws NullPointerException if `relation` is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if there is no such link.
  public ResponseAssert hasLink(String relation) {
    requireNonNull(relation, "The link relation should not be null");
    isNotNull();
    if (!actual.hasLink(relation)) {
      throw assertionError(shouldHaveLink(actual, relation));
    }
    return myself;
  }

  private ResponseAssert hasStatusFamily(Response.Status.Family family) {
    isNotNull();
    if (Response.Status.Family.familyOf(actual.getStatus()) != family) {
      throw assertionError(shouldHaveStatusFamily(actual, family));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has an entity.
  ///
  /// Example:
  ///
  /// ```java
  /// // this assertion succeeds
  /// assertThat(Response.ok("Ada").build()).hasEntity();
  ///
  /// // this assertion fails
  /// assertThat(Response.noContent().build()).hasEntity();
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual [Response] has no entity.
  /// @throws IllegalStateException if the response is closed.
  public ResponseAssert hasEntity() {
    isNotNull();
    if (!actual.hasEntity()) {
      throw assertionError(shouldHaveEntity(actual));
    }
    return myself;
  }

  /// Verifies that the actual [Response] has an entity of the given type and navigates to it.
  ///
  /// An entity which already has the given type is returned as is, as in a response built on the server.
  /// Otherwise it is read with [Response#readEntity(Class)], as in a response received by a client.
  /// Reading consumes the entity stream: call [Response#bufferEntity()] first to read it more than once.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).entity(String.class).isEqualTo("Ada");
  ///
  /// // this assertion fails
  /// assertThat(response).entity(Integer.class);
  /// ```
  ///
  /// @param <T> the type of the entity
  /// @param type the type of the entity.
  /// @return a new assertion object for the entity.
  /// @throws NullPointerException if the type is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual [Response] has no entity, or one built with another type.
  /// @throws jakarta.ws.rs.ProcessingException if a received entity cannot be converted to the type.
  public final <T> ObjectAssert<T> entity(Class<T> type) {
    requireNonNull(type, "The entity type should not be null");
    return navigate(() -> {
      hasEntity();
      return withStateOf(info, new ObjectAssert<>(readEntity(type)));
    }, () -> new ObjectAssert<>((T) null));
  }

  /// Verifies that the actual [Response] has an entity of the given generic type and navigates to it.
  ///
  /// An entity which already has the raw type is returned as is, as in a response built on the server.
  /// Its type arguments cannot be checked: a `List` of numbers is accepted as a `List` of strings.
  /// Otherwise it is read with [Response#readEntity(GenericType)], as in a response received by a client.
  /// Reading consumes the entity stream: call [Response#bufferEntity()] first to read it more than once.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok(List.of("Ada", "Grace")).build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).entity(new GenericType<List<String>>() {}).isEqualTo(List.of("Ada", "Grace"));
  ///
  /// // this assertion fails
  /// assertThat(response).entity(new GenericType<Set<String>>() {});
  /// ```
  ///
  /// @param <T> the type of the entity
  /// @param type the type of the entity.
  /// @return a new assertion object for the entity.
  /// @throws NullPointerException if the type is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual [Response] has no entity, or one built with another type.
  /// @throws jakarta.ws.rs.ProcessingException if a received entity cannot be converted to the type.
  public final <T> ObjectAssert<T> entity(GenericType<T> type) {
    requireNonNull(type, "The entity type should not be null");
    return navigate(() -> {
      hasEntity();
      return withStateOf(info, new ObjectAssert<>(readEntity(type)));
    }, () -> new ObjectAssert<>((T) null));
  }

  /// Verifies that the actual [Response] has an entity of the given type and navigates to the assertions created by
  /// the factory.
  ///
  /// The entity is read as by [#entity(Class)].
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok("Ada").build();
  ///
  /// // this assertion succeeds
  /// assertThat(response).entity(String.class, InstanceOfAssertFactories.STRING).startsWith("A");
  ///
  /// // this assertion fails
  /// assertThat(response).entity(String.class, InstanceOfAssertFactories.STRING).startsWith("G");
  /// ```
  ///
  /// @param <T> the type of the entity
  /// @param <A> the type of the assertions
  /// @param type the type of the entity.
  /// @param assertFactory the factory of the assertions.
  /// @return a new assertion object for the entity.
  /// @throws NullPointerException if the type or the factory is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual [Response] has no entity, or one built with another type.
  /// @throws AssertionError if the factory does not accept the entity.
  /// @throws jakarta.ws.rs.ProcessingException if a received entity cannot be converted to the type.
  public final <T, A extends AbstractAssert<?, ?>> A entity(Class<T> type,
                                                            InstanceOfAssertFactory<?, A> assertFactory) {
    requireNonNull(type, "The entity type should not be null");
    requireNonNull(assertFactory, "The assert factory should not be null");
    return navigate(() -> {
      hasEntity();
      return as(new ObjectAssert<>(readEntity(type)), assertFactory);
    }, () -> assertFactory.createAssert((Object) null));
  }

  /// Verifies that the actual [Response] has an entity of the given generic type and navigates to the assertions
  /// created by the factory.
  ///
  /// The entity is read as by [#entity(GenericType)], so only the raw type of a built entity is checked.
  ///
  /// Example:
  ///
  /// ```java
  /// Response response = Response.ok(List.of("Ada", "Grace")).build();
  /// var names = new GenericType<List<String>>() {};
  ///
  /// // this assertion succeeds
  /// assertThat(response).entity(names, InstanceOfAssertFactories.list(String.class)).hasSize(2);
  ///
  /// // this assertion fails
  /// assertThat(response).entity(names, InstanceOfAssertFactories.list(String.class)).isEmpty();
  /// ```
  ///
  /// @param <T> the type of the entity
  /// @param <A> the type of the assertions
  /// @param type the type of the entity.
  /// @param assertFactory the factory of the assertions.
  /// @return a new assertion object for the entity.
  /// @throws NullPointerException if the type or the factory is `null`.
  /// @throws AssertionError if the actual [Response] is `null`.
  /// @throws AssertionError if the actual [Response] has no entity, or one built with another type.
  /// @throws AssertionError if the factory does not accept the entity.
  /// @throws jakarta.ws.rs.ProcessingException if a received entity cannot be converted to the type.
  public final <T, A extends AbstractAssert<?, ?>> A entity(GenericType<T> type,
                                                            InstanceOfAssertFactory<?, A> assertFactory) {
    requireNonNull(type, "The entity type should not be null");
    requireNonNull(assertFactory, "The assert factory should not be null");
    return navigate(() -> {
      hasEntity();
      return as(new ObjectAssert<>(readEntity(type)), assertFactory);
    }, () -> assertFactory.createAssert((Object) null));
  }

  private <A extends AbstractAssert<?, ?>> A as(ObjectAssert<?> entity, InstanceOfAssertFactory<?, A> assertFactory) {
    // asInstanceOf does not pass on the whole state
    return withStateOf(info, withStateOf(info, entity).asInstanceOf(assertFactory));
  }

  private <T> T readEntity(Class<T> type) {
    Object entity = actual.getEntity();
    if (type.isInstance(entity)) {
      return type.cast(entity);
    }
    try {
      return actual.readEntity(type);
    } catch (IllegalStateException e) {
      // thrown by responses built on the server, which have nothing to read from
      throw assertionError(shouldHaveEntityOfType(actual, type));
    }
  }

  @SuppressWarnings("unchecked") // the type arguments are erased, so only the raw type can be checked
  private <T> T readEntity(GenericType<T> type) {
    Object entity = actual.getEntity();
    if (type.getRawType().isInstance(entity)) {
      return (T) entity;
    }
    try {
      return actual.readEntity(type);
    } catch (IllegalStateException e) {
      // thrown by responses built on the server, which have nothing to read from
      throw assertionError(shouldHaveEntityOfType(actual, type));
    }
  }

  // some implementations return a map which is case-sensitive, although header names are not
  private List<String> headerValues(String name) {
    List<List<String>> matches = actual.getStringHeaders().entrySet().stream()
                                       .filter(header -> header.getKey().equalsIgnoreCase(name))
                                       .map(Map.Entry::getValue)
                                       .toList();
    return matches.isEmpty() ? null : matches.stream().flatMap(List::stream).toList();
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
