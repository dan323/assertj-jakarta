# Project Context and Agent Guidelines

This file defines the technical stack, development conventions, and documentation standards for this repository. All AI agents, code generators, and automated review tools must strictly adhere to these rules. If a more specific `AGENTS.md` exists deeper in the tree, follow that file for the narrower scope.

Follow the [project's contribution guidelines](CONTRIBUTING.md).

## Technical Stack
* **Build Toolchain**: Use JDK 25 or newer to build the project and generate documentation.
* **Production Code Compatibility**: Target the language version declared in the `maven.compiler.release` property of the root POM.
  * Do *not* use preview features or APIs introduced in later Java versions.
* **Dependency Management**: Maven (always use the wrapper via `./mvnw`).
* **Testing Ecosystem**: JUnit and AssertJ.

## Branch Names
* Name a branch after its change, in lowercase words separated by hyphens (e.g., `header-case`).
* Start the name of a bug fix branch with `fix/` or `bug/` (e.g., `fix/header-case`): this labels the pull request `bug`, which lists it under "Bug fixes" in the release notes.
* Use no other prefix. Most other labels are added from the changed files (see `.github/labeler.yml`), but not `dependencies`: add it by hand to a manual dependency update, so that it is listed under "Dependency updates".

## Code and Testing Conventions

### Visibility and Structure
* Each `assertj-jakarta-<name>` module follows the layout of AssertJ Guava: assertions and entry points in the `api` package, error messages in the `error` package, and a `module-info.java`.
* Write the tests of `assertj-jakarta-<name>` in the `assertj-jakarta-tests/assertj-jakarta-<name>-tests` module, under the `io.github.dan323.assertj.jakarta.tests.<name>` package; the production modules have no tests.
  * The `src/test/java/example` directory of a production module holds the code examples of its user guide, not tests.
* Prefer `package-private` (no modifier) visibility for test classes and methods.
  * `@Nested` test classes, test helper methods, and test constants should also be package-private (or `private` where appropriate).
* Write exactly one JUnit test class for each assertion method under test in the public API (e.g., `JsonObjectAssert_at_Test` tests `JsonObjectAssert#at`).
* **Naming Convention**: Use `<AssertClass>_<assertion>_Test` for the class name.
* **Method Names**: Use underscore-based (snake_case) naming rather than camelCase for unit test methods.
* **Variable Declarations**: `var` is permitted for local variables in test methods when the right-hand side type is explicit.

### Writing Assertions
* An assertion first checks that the actual value is not null (`isNotNull()`), validates its arguments, and returns `myself`.
* Put each error message in an `ErrorMessageFactory` class in the `error` package, named `Should...`.
* An assertion that navigates to another assertion object must pass on the description, representation and overriding error message, using `AssertionStates.withStateOf`.
* An `assertThat` overload takes precedence over the AssertJ one for a supertype, so its return type must keep the assertions of that supertype (`Map`, `List`, `Throwable`).
* Offer an `InstanceOfAssertFactory` in `InstanceOfAssertFactories` for each new assertion type.
* A new assertion also needs an entry in the module's user guide (`src/docs/antora`), and a code example if it shows something new. `README.md` does not list the assertions.

### Test Architecture (GIVEN/WHEN/THEN)
* Use `GIVEN`, `WHEN`, and `THEN` steps in tests. Steps can be combined or omitted if a separate step does not improve readability; the `WHEN` step, whether separate or combined, must contain the test target.
* **Assertions**: Prefer `BDDAssertions.then` over `Assertions.assertThat` for assertions in the `THEN` step.
* **Exception Testing**: Use `AssertionsUtil.expectAssertionError` for tests expecting an `AssertionError`.
* **Imports**: Use static imports when it improves code readability.

### Reference Unit Test Example
```java
import static io.github.dan323.assertj.jakarta.json.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.json.error.ShouldHaveValueAt.shouldHaveValueAt;
import static io.github.dan323.assertj.jakarta.tests.json.util.AssertionsUtil.expectAssertionError;
import static org.assertj.core.api.BDDAssertions.then;
import static org.assertj.core.util.FailureMessages.actualIsNull;

import org.junit.jupiter.api.Test;

import jakarta.json.Json;
import jakarta.json.JsonObject;

class JsonObjectAssert_at_Test {

  @Test
  void should_fail_if_actual_is_null() {
    // GIVEN
    JsonObject actual = null;
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).at("/name"));
    // THEN
    then(assertionError).hasMessage(actualIsNull());
  }

  @Test
  void should_fail_if_pointer_references_nothing() {
    // GIVEN
    JsonObject actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN
    var assertionError = expectAssertionError(() -> assertThat(actual).at("/missing"));
    // THEN
    then(assertionError).hasMessage(shouldHaveValueAt(actual, "/missing").create());
  }

  @Test
  void should_pass_if_pointer_references_a_value() {
    // GIVEN
    JsonObject actual = Json.createObjectBuilder().add("name", "Ada").build();
    // WHEN/THEN
    assertThat(actual).at("/name");
  }

}
```

## Javadoc Rules (JDK Markdown)

Documentation comments must use Markdown, specifically the [CommonMark](https://spec.commonmark.org/) variant supported by the standard `javadoc` doclet, alongside extensions for Javadoc tags and links to program elements.
Public assertions show a passing and a failing example.

### Syntax and Formatting

* **Prefix**: Always use the `///` (three forward slashes) prefix for documentation comments instead of the traditional `/** ... */` block.
* **Styling**: Use standard Markdown syntax (e.g., `**bold**`, `_italic_`, `[link](url)`). **Never use HTML tags** (such as `<p>`, `<ul>`, `<code>`).
* **Line Breaks**: Use plain newlines to separate consecutive sentences or paragraphs in documentation comments. Do not use `<br>`; if you need a new paragraph, insert a blank line instead.
* **Code Blocks**: Enclose code examples in fenced `java` code blocks. Do not use `<pre><code>` or inline `{@code ...}` for multi-line snippets.
* **Lists**: Create lists using standard Markdown lists (`-` or `1.`).
* **Tags**: Place standard Javadoc tags at the end of the comment block, formatting their accompanying descriptions in Markdown. Tags should appear following Oracle's standard order:
  1. `@author` (classes and interfaces only)
  2. `@param` (methods and constructors only)
  3. `@return` (methods only)
  4. `@throws`
  5. `@see`
  6. `@since`
  7. `@deprecated`

### Referencing Program Elements (Links)

Use the extended Markdown reference link syntax instead of traditional `{@link ...}` or `{@linkplain ...}` inline tags:

* **Within the Same Class**: Reference local methods or fields directly in square brackets: `[#localMethod()]` or `[#localField]`.
* **Other Classes and Packages**: Use simple names if imported `[String]`, fully qualified names if not `[java.util.List]`, or reference entire packages via `[java.util]`. Never unnecessarily qualify a link to an already imported type. If an import exists solely for Javadoc references, delete the import and use the fully qualified name instead.
* **Members of Other Classes**: Join class and member using the `#` symbol: `[String#chars()]` or `[String#CASE_INSENSITIVE_ORDER]`.
* **Methods with Varargs**: Use standard ellipsis notation inside the signature: `[String#format(String, Object...)]`.
* **Custom Link Text**: Use the `[alternative text][Element]` syntax.
* **Escaping Brackets**: Escape array parameter brackets with backslashes: `[String#copyValueOf(char\[\])]`.

## Build and Run Commands

Use the Maven wrapper for the following verification and formatting commands:

* **License Headers**: `./mvnw license:format` to add or update license headers.
* **Code Formatting**: `./mvnw spotless:apply` to format code and optimize imports.
* **Verification**:
  * **Single Test Class**: `./mvnw clean test -Dtest=<test-class-name> -Dsurefire.failIfNoSpecifiedTests=false` to ensure all tests in a class pass (e.g., `./mvnw clean test -Dtest=JsonObjectAssert_at_Test -Dsurefire.failIfNoSpecifiedTests=false`).
  * **Module Test Suite**: `./mvnw -pl <test-module-path> -am clean test` to ensure all tests in a module pass (e.g., `./mvnw -pl assertj-jakarta-tests/assertj-jakarta-json-tests -am clean test`).
  * **Full Test Suite**: `./mvnw clean verify` to ensure all tests and verifications pass.
* **Documentation**:
  * `./mvnw clean package javadoc:javadoc -DskipTests` to generate Javadoc documentation.
  * `./mvnw -pl <module-name> antora` to preview a user guide in `<module-name>/target/site`.

## Strict Restrictions (Do Not)

* **No Unapproved Dependencies**: Do not add dependencies to a production module other than `assertj-core` with `compile` scope (default) and the Jakarta API it asserts on with `provided` scope. Implementations of the Jakarta APIs belong to the test modules, with `test` scope.
* **No Kotlin**: Do not suggest Kotlin alternatives or mix Kotlin into the codebase.
