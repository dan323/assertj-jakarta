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
package io.github.dan323.assertj.jakarta.mail.api;

import java.util.Arrays;

import org.assertj.core.api.InstanceOfAssertFactory;

import jakarta.mail.Address;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.Part;

/// [InstanceOfAssertFactory] instances for Jakarta Mail types.
///
/// @author dan323
/// @see org.assertj.core.api.InstanceOfAssertFactories
public interface InstanceOfAssertFactories {

  /// [InstanceOfAssertFactory] for a [Message].
  InstanceOfAssertFactory<Message, MessageAssert> MESSAGE = new InstanceOfAssertFactory<>(Message.class,
                                                                                          Assertions::assertThat);

  /// [InstanceOfAssertFactory] for an [Address].
  InstanceOfAssertFactory<Address, AddressAssert> ADDRESS = new InstanceOfAssertFactory<>(Address.class,
                                                                                          Assertions::assertThat);

  /// [InstanceOfAssertFactory] for an array of [Address]es, such as the one returned by [Message#getFrom()].
  InstanceOfAssertFactory<Address[], AddressListAssert> ADDRESSES = new InstanceOfAssertFactory<>(Address[].class,
                                                                                                  addresses -> new AddressListAssert(addresses == null
                                                                                                      ? null
                                                                                                      : Arrays.asList(addresses)));

  /// [InstanceOfAssertFactory] for a [Part].
  InstanceOfAssertFactory<Part, PartAssert> PART = new InstanceOfAssertFactory<>(Part.class, Assertions::assertThat);

  /// [InstanceOfAssertFactory] for the body parts of a [Multipart].
  InstanceOfAssertFactory<Multipart, PartListAssert> PARTS = new InstanceOfAssertFactory<>(Multipart.class,
                                                                                           multipart -> new PartListAssert(multipart == null
                                                                                               ? null
                                                                                               : PartAssert.read(() -> PartAssert.bodyParts(multipart))));

}
