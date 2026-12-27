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

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.SoftAssertions;

import jakarta.validation.ConstraintViolationException;

/// Navigation which soft assertions can continue after.
final class SoftNavigation {

  private SoftNavigation() {
    // utility class
  }

  /// Runs the navigation through `check`, and passes its result on through `hook`.
  /// If `check` collects a failure instead of throwing it, returns assertions whose own failures are discarded, so
  /// that the calls chained after a failed navigation report nothing more.
  static <A extends AbstractAssert<?, ?>> A navigate(Consumer<Runnable> check, UnaryOperator<A> hook,
                                                     Supplier<A> navigation, Supplier<A> deadEnd) {
    var result = new ArrayList<A>(1);
    check.accept(() -> result.add(navigation.get()));
    if (!result.isEmpty()) {
      return hook.apply(result.get(0));
    }
    var discarded = new SoftAssertions().proxy(ConstraintViolationExceptionAssert.class, ConstraintViolationException.class,
                                               null);
    return discarded.getForProxy(deadEnd.get());
  }

}
