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
package io.github.dan323.assertj.jakarta.tests.mail.api;

import static io.github.dan323.assertj.jakarta.mail.api.InstanceOfAssertFactories.PART;
import static io.github.dan323.assertj.jakarta.tests.mail.util.Messages.textPart;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import jakarta.mail.MessagingException;

class InstanceOfAssertFactories_part_Test {

  @Test
  void should_create_a_PartAssert() throws MessagingException {
    // GIVEN
    Object actual = textPart("Hello", "plain");
    // WHEN/THEN
    assertThat(actual).asInstanceOf(PART).hasContentType("text/plain");
  }

}
