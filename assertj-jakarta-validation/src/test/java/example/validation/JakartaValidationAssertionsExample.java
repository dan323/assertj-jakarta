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
package example.validation;

// @formatter:off

// tag::imports[]
import static org.assertj.core.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.validation.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.validation.api.InstanceOfAssertFactories.CONSTRAINT_VIOLATIONS;
// end::imports[]

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// not run by the build (class name does not match *Test)
class JakartaValidationAssertionsExample {

  record User(@NotBlank String name, @Email(message = "not a valid email") String email) {
  }

  private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

  @Test
  void violations() {
    // tag::violations[]
    Set<ConstraintViolation<User>> violations = validator.validate(new User("Ada", "not an email"));

    assertThat(violations).hasViolation("email", Email.class)
                          .hasNoViolationsAt("name")
                          .hasSize(1); // Iterable assertions are available too
    // end::violations[]
  }

  @Test
  void moreViolations() {
    // tag::more-violations[]
    Set<ConstraintViolation<User>> violations = validator.validate(new User("Ada", "not an email"));

    assertThat(violations).hasViolation("email")
                          .doesNotHaveViolation("email", NotBlank.class)
                          .hasViolationWithMessage("email", "not a valid email")
                          .hasViolationsExactlyAt("email");
    // end::more-violations[]
  }

  @Test
  void violationList() {
    // tag::violation-list[]
    Comparator<ConstraintViolation<User>> byPath = Comparator.comparing(violation -> violation.getPropertyPath().toString());
    List<ConstraintViolation<User>> violations = new ArrayList<>(validator.validate(new User("", "not an email")));
    violations.sort(byPath);

    assertThat(violations).isSortedAccordingTo(byPath) // List assertions are available too
                          .hasViolationsExactlyAt("email", "name");
    // end::violation-list[]
  }

  @Test
  void singleViolation() {
    // tag::single-violation[]
    Set<ConstraintViolation<User>> violations = validator.validate(new User("Ada", "not an email"));

    assertThat(violations).violation("email", Email.class)
                          .hasMessageTemplate("not a valid email")
                          .hasInvalidValue("not an email");
    // end::single-violation[]
  }

  @Test
  void exception() {
    // tag::exception[]
    var exception = new ConstraintViolationException(validator.validate(new User("Ada", "not an email")));

    assertThat(exception).hasMessageContaining("email")
                         .constraintViolations()
                         .hasViolation("email", Email.class);
    // end::exception[]
  }

  @Test
  void factory() {
    // tag::factory[]
    Object actual = validator.validate(new User("", "ada@example.org"));

    assertThat(actual).asInstanceOf(CONSTRAINT_VIOLATIONS)
                      .hasViolation("name", NotBlank.class);
    // end::factory[]
  }

}
// @formatter:on
