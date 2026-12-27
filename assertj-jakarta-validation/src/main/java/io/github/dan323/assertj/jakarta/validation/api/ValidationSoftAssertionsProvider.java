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
package io.github.dan323.assertj.jakarta.validation.api;

import java.util.Set;

import org.assertj.core.api.SoftAssertionsProvider;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/// Soft `assertThat` entry points of AssertJ Jakarta Validation.
///
/// Implement it, together with the providers of other modules, to have all the soft assertions in one class.
///
/// @author dan323
public interface ValidationSoftAssertionsProvider extends SoftAssertionsProvider {

  /// Creates soft assertions for the given value.
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value.
  /// @return the soft [ConstraintViolationsAssert].
  @SuppressWarnings({ "unchecked", "rawtypes" }) // there are no class literals for generic types
  default <T> ConstraintViolationsAssert<T> assertThat(final Set<ConstraintViolation<T>> actual) {
    return (ConstraintViolationsAssert<T>) proxy((Class) ConstraintViolationsAssert.class, (Class) Iterable.class, actual);
  }

  /// Creates soft assertions for the given value.
  ///
  /// @param <T> the type of the validated bean
  /// @param actual the actual value.
  /// @return the soft [ConstraintViolationAssert].
  @SuppressWarnings({ "unchecked", "rawtypes" }) // there are no class literals for generic types
  default <T> ConstraintViolationAssert<T> assertThat(final ConstraintViolation<T> actual) {
    return (ConstraintViolationAssert<T>) proxy((Class) ConstraintViolationAssert.class, (Class) ConstraintViolation.class,
                                                actual);
  }

  /// Creates soft assertions for the given value.
  ///
  /// @param actual the actual value.
  /// @return the soft [ConstraintViolationExceptionAssert].
  default ConstraintViolationExceptionAssert assertThat(final ConstraintViolationException actual) {
    return proxy(ConstraintViolationExceptionAssert.class, ConstraintViolationException.class, actual);
  }

}
