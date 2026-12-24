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

import org.assertj.core.api.InstanceOfAssertFactory;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

/// [InstanceOfAssertFactory] instances for Jakarta RESTful Web Services types.
///
/// @author dan323
/// @see org.assertj.core.api.InstanceOfAssertFactories
public interface InstanceOfAssertFactories {

  /// [InstanceOfAssertFactory] for a [Response].
  InstanceOfAssertFactory<Response, ResponseAssert> RESPONSE = new InstanceOfAssertFactory<>(Response.class,
                                                                                             Assertions::assertThat);

  /// [InstanceOfAssertFactory] for a [WebApplicationException].
  InstanceOfAssertFactory<WebApplicationException, WebApplicationExceptionAssert> WEB_APPLICATION_EXCEPTION = new InstanceOfAssertFactory<>(WebApplicationException.class,
                                                                                                                                            Assertions::assertThat);

}
