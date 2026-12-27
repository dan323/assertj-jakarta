# AssertJ Jakarta

[AssertJ](https://assertj.github.io/doc/) assertions for Jakarta EE APIs.
This is a community project, not part of the AssertJ organization.

| Module                              | Entry point (`io.github.dan323.assertj.jakarta.*`) | Assertions on                                                        | User guide                                                                        |
|-------------------------------------|----------------------------------------------------|----------------------------------------------------------------------|-----------------------------------------------------------------------------------|
| `assertj-jakarta-validation`        | `validation.api.Assertions`                        | `ConstraintViolation`, a set of them, `ConstraintViolationException` | [Validation](https://dan323.github.io/assertj-jakarta/validation/index.html)      |
| `assertj-jakarta-json`              | `json.api.Assertions`                              | `JsonValue`, `JsonObject`, `JsonArray`                               | [JSON Processing](https://dan323.github.io/assertj-jakarta/json/index.html)       |
| `assertj-jakarta-ws-rs`             | `ws.rs.api.Assertions`                             | `Response`, `WebApplicationException`                                | [RESTful Web Services](https://dan323.github.io/assertj-jakarta/ws-rs/index.html) |
| `assertj-jakarta-mail` (from 0.2.0) | `mail.api.Assertions`                              | `Message`                                                            | [Mail](https://dan323.github.io/assertj-jakarta/mail/index.html)                  |

`assertThat` on a `JsonObject` or `JsonArray` also offers the AssertJ `Map` or `List` assertions, and on a `ConstraintViolationException` the `Throwable` ones.
Each module also has an `InstanceOfAssertFactories` interface for `asInstanceOf`.
The Jakarta APIs have `provided` scope: bring your own version and implementation.

```java
assertThat(violations).hasViolation("email", Email.class);
assertThat(json).at("/address/city").isEqualToJson("\"Paris\"");
assertThat(response).hasStatus(Response.Status.OK);
```

## Installation

The modules are on [Maven Central](https://central.sonatype.com/namespace/io.github.dan323).
Import the BOM to keep their versions aligned:

```xml
<dependency>
  <groupId>io.github.dan323</groupId>
  <artifactId>assertj-jakarta-bom</artifactId>
  <version>0.1.0</version>
  <type>pom</type>
  <scope>import</scope>
</dependency>
```

Import it in `dependencyManagement`, then depend on the modules you need with `test` scope, for example `assertj-jakarta-json`.
See [releasing](RELEASING.md) for how releases are made.

## Compatibility

| assertj-jakarta | AssertJ          | Jakarta EE |
|-----------------|------------------|------------|
| 0.1.x           | 3.19.0 to 3.27.7 | 10 and 11  |
| 0.2.x           | 3.19.0 to 3.27.7 | 10 and 11  |

Java 17 or later is required.
`assertj-jakarta-mail` is new in 0.2.0, and requires Jakarta Mail 2.1.
AssertJ 4 is not supported yet ([#17](https://github.com/dan323/assertj-jakarta/issues/17)).
OSGi containers, such as Eclipse, are stricter: they need AssertJ 3.27 and Jakarta EE 11.

## Relation to AssertJ

This is a community extension, not part of the AssertJ organization.
The AssertJ team [prefers that it stays one](https://github.com/orgs/assertj/discussions/4595) for now.
The modules follow AssertJ's formatter, import order, license header and error message conventions.

## Layout

The layout follows AssertJ Guava: assertions in `api`, error messages in `error`, a `module-info.java` and OSGi manifest per module.
Tests live in `assertj-jakarta-tests`, one `<AssertClass>_<assertion>_Test` class per assertion.
See the [contributing guide](CONTRIBUTING.md) for the conventions on Javadoc and tests.

## User guides

The guides are published at <https://dan323.github.io/assertj-jakarta/>.

Each module keeps an [Antora](https://antora.org) guide in `src/docs/antora`, with its code examples in `src/test/java/example`.
The examples are compiled with the module's tests, so an API change that breaks them fails the build.
To preview a guide (the repository needs at least one commit):

```shell
./mvnw -pl assertj-jakarta-json antora
```

Then open `assertj-jakarta-json/target/site/index.html`.

## Build

Requires JDK 25 or newer; the artifacts target Java 17.

```shell
./mvnw clean verify
```
