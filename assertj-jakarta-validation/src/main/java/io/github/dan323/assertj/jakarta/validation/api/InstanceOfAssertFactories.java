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

import java.util.List;

import org.assertj.core.api.InstanceOfAssertFactory;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;

/// [InstanceOfAssertFactory] instances for Jakarta Validation types.
///
/// @author dan323
/// @see org.assertj.core.api.InstanceOfAssertFactories
public interface InstanceOfAssertFactories {

  /// [InstanceOfAssertFactory] for constraint violations, assuming `Object` as bean type.
  ///
  /// @see #constraintViolations(Class)
  @SuppressWarnings("rawtypes") // rawtypes: using Class instance
  InstanceOfAssertFactory<Iterable, ConstraintViolationsAssert<Object>> CONSTRAINT_VIOLATIONS = constraintViolations(Object.class);

  /// [InstanceOfAssertFactory] for constraint violations.
  ///
  /// @param <T> the type of the validated bean
  /// @param beanType the bean type instance
  /// @return the factory instance
  ///
  /// @see #CONSTRAINT_VIOLATIONS
  @SuppressWarnings({ "rawtypes", "unchecked", "unused" }) // unused: parameter needed for type inference
  static <T> InstanceOfAssertFactory<Iterable, ConstraintViolationsAssert<T>> constraintViolations(Class<T> beanType) {
    return new InstanceOfAssertFactory<>(Iterable.class,
                                         actual -> new ConstraintViolationsAssert<>((Iterable<ConstraintViolation<T>>) actual));
  }

  /// [InstanceOfAssertFactory] for a list of constraint violations, assuming `Object` as bean type.
  ///
  /// @see #constraintViolationList(Class)
  @SuppressWarnings("rawtypes") // rawtypes: using Class instance
  InstanceOfAssertFactory<List, ConstraintViolationListAssert<Object>> CONSTRAINT_VIOLATION_LIST = constraintViolationList(Object.class);

  /// [InstanceOfAssertFactory] for a list of constraint violations.
  ///
  /// @param <T> the type of the validated bean
  /// @param beanType the bean type instance
  /// @return the factory instance
  ///
  /// @see #CONSTRAINT_VIOLATION_LIST
  @SuppressWarnings({ "rawtypes", "unchecked", "unused" }) // unused: parameter needed for type inference
  static <T> InstanceOfAssertFactory<List, ConstraintViolationListAssert<T>> constraintViolationList(Class<T> beanType) {
    return new InstanceOfAssertFactory<>(List.class,
                                         actual -> new ConstraintViolationListAssert<>((List<ConstraintViolation<T>>) actual));
  }

  /// [InstanceOfAssertFactory] for a [ConstraintViolationException].
  InstanceOfAssertFactory<ConstraintViolationException, ConstraintViolationExceptionAssert> CONSTRAINT_VIOLATION_EXCEPTION = new InstanceOfAssertFactory<>(ConstraintViolationException.class,
                                                                                                                                                           Assertions::assertThat);

  /// [InstanceOfAssertFactory] for a single [ConstraintViolation], assuming `Object` as bean type.
  ///
  /// @see #constraintViolation(Class)
  @SuppressWarnings("rawtypes") // rawtypes: using Class instance
  InstanceOfAssertFactory<ConstraintViolation, ConstraintViolationAssert<Object>> CONSTRAINT_VIOLATION = constraintViolation(Object.class);

  /// [InstanceOfAssertFactory] for a single [ConstraintViolation].
  ///
  /// @param <T> the type of the validated bean
  /// @param beanType the bean type instance
  /// @return the factory instance
  ///
  /// @see #CONSTRAINT_VIOLATION
  @SuppressWarnings({ "rawtypes", "unchecked", "unused" }) // unused: parameter needed for type inference
  static <T> InstanceOfAssertFactory<ConstraintViolation, ConstraintViolationAssert<T>> constraintViolation(Class<T> beanType) {
    return new InstanceOfAssertFactory<>(ConstraintViolation.class,
                                         actual -> new ConstraintViolationAssert<>((ConstraintViolation<T>) actual));
  }

}
