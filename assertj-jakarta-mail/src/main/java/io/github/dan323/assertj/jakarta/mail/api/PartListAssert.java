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

import java.util.ArrayList;
import java.util.List;

import org.assertj.core.api.AbstractListAssert;

import jakarta.mail.Part;

/// Assertions for a list of [Part]s, including all the assertions available for a [List].
/// The assertions on a single element, such as [#first()], are [PartAssert]s.
///
/// To create an instance of this class, navigate to it from a [MessageAssert] or a
/// [PartAssert], or use [InstanceOfAssertFactories#PARTS].
///
/// @author dan323
public class PartListAssert extends AbstractListAssert<PartListAssert, List<? extends Part>, Part, PartAssert> {

  /// Creates a new assertion for the given parts.
  ///
  /// @param actual the actual value
  protected PartListAssert(final List<? extends Part> actual) {
    super(actual, PartListAssert.class);
  }

  @Override
  protected PartAssert toAssert(Part value, String description) {
    return new PartAssert(value).as(description);
  }

  @Override
  protected PartListAssert newAbstractIterableAssert(Iterable<? extends Part> iterable) {
    List<Part> parts = new ArrayList<>();
    iterable.forEach(parts::add);
    return new PartListAssert(parts);
  }

}
