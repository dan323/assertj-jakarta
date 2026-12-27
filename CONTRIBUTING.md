# Contributing

Thank you for your interest in AssertJ Jakarta!

This is a community project which is meant to be proposed to AssertJ, so it follows [AssertJ's contribution guidelines](https://github.com/assertj/assertj/blob/main/CONTRIBUTING.md) closely.
To make your pull request easy to review, please note the following guidelines, including the legal contributor agreement.

## Proposing an assertion

Open an issue first, and show the check you write by hand today.
Assertions are chosen by how often real projects need them.

## Guidelines

* Use JDK 25 or newer to build the project. The artifacts target Java 17.
* Use the [AssertJ Eclipse formatting preferences](eclipse/assertj-eclipse-formatter.xml) (for IntelliJ IDEA users, you can import them with the [Adapter for Eclipse Code Formatter](https://plugins.jetbrains.com/plugin/6546-adapter-for-eclipse-code-formatter) plugin).
* Write a complete Javadoc for each assertion method, with a succeeding and a failing code example.
* Write Javadoc in Markdown using `///` comments.
* Put each error message in an `ErrorMessageFactory` named `Should...`, in the module's `error` package.
* Put tests in `assertj-jakarta-tests`, not in the production modules.
* Write one JUnit test class for each assertion method, named `<AssertClass>_<assertion>_Test`, with `package-private` visibility.
* Name test methods with underscores, such as `should_fail_if_actual_is_null` or `should_pass_if_...`.
* Put `GIVEN` `WHEN` `THEN` steps in each test; prefer `BDDAssertions.then` over `Assertions.assertThat` in the `THEN` step. Steps can be combined or omitted if a separate step does not help readability, as long as the `WHEN` step contains the test target.
* Use `AssertionsUtil.expectAssertionError` for tests expecting an `AssertionError`.
* Use static imports when they make the code more readable.
* Run `./mvnw license:format spotless:apply` before submitting, as the build fails on a missing license header or unformatted code.
* Run `./mvnw clean verify` to make sure all tests pass.

A good test to use as a reference is [`JsonObjectAssert_at_Test`](assertj-jakarta-tests/assertj-jakarta-json-tests/src/test/java/io/github/dan323/assertj/jakarta/tests/json/api/JsonObjectAssert_at_Test.java).

## Binary compatibility

Only a major version may break binary compatibility, for example by removing a public method or changing its return type. This also applies to 0.x versions.
`./mvnw verify` checks this by comparing each module with its latest release using [japicmp](https://siom79.github.io/japicmp/).
A breaking change needs the next major version, see [RELEASING.md](RELEASING.md#major-versions).
The report is in `<module>/target/japicmp`.

## Navigation methods

Methods such as `at` or `violation` change the object under test to a related one.
The assertion they return must keep the description, representation and overriding error message: use `AssertionStates.withStateOf`.

An `assertThat` overload takes precedence over the AssertJ one for a supertype, so its return type must keep the assertions of that supertype, such as those of `Map`, `List` or `Throwable`.

## Documentation

Each module keeps its [Antora](https://antora.org) user guide in `src/docs/antora`, with its code examples in `src/test/java/example`.
The examples are compiled with the module's tests, so an API change which breaks them fails the build.
They are not run as tests, because some of them fail on purpose.

A new assertion needs an entry in the module's guide.

To preview a guide, then open `<module>/target/site/index.html`:

```shell
./mvnw -pl assertj-jakarta-json antora
```

## Pull requests

Rebase your branch on `main` rather than merging `main` into it.

The release notes are generated from the titles of the merged pull requests, so write a title which makes sense to a user.
Labels place each pull request in the right section. Most are added from the changed files; `bug` is only added to branches starting with `fix/` or `bug/`, so maintainers add it to other bug fixes.
Pull requests from forks are labelled by maintainers.

## Legal disclaimer

Project license: Apache License Version 2.0

As a contributor:

* You will only submit contributions where you have authored 100% of the content.
* You will only submit contributions to which you have the necessary rights. This means that if you are employed, you have received the necessary permissions from your employer to make the contributions.
* Whatever content you contribute will be provided under the project license.
