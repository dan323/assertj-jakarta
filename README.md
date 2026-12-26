# AssertJ Jakarta

[AssertJ](https://assertj.github.io/doc/) assertions for Jakarta EE APIs.
This is a community project, not part of the AssertJ organization.

| Module                       | Entry point (`io.github.dan323.assertj.jakarta.*`) | Assertions                                                                                                                                                                                                    |
|------------------------------|----------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `assertj-jakarta-validation` | `validation.api.Assertions`                        | `hasViolation`, `hasNoViolationsAt`, `doesNotHaveViolation`, `hasViolationWithMessage`, `hasViolationsExactlyAt`, `violation` (with `hasMessage`, `hasMessageTemplate`, `hasInvalidValue`, `hasConstraint`), `constraintViolations` (from a `ConstraintViolationException`) |
| `assertj-jakarta-json`       | `json.api.Assertions`                              | `hasValueType`, `isString`, `at`, `isNumber`, `isTrue`, `isFalse`, `isJsonNull`, `hasSize`, `containsKeys`, `doesNotHaveValueAt`, `isEqualToJson`, `asJsonObject`, `asJsonArray`                              |
| `assertj-jakarta-ws-rs`      | `ws.rs.api.Assertions`                             | `hasStatus`, `hasMediaType`, `hasHeader`, `isSuccessful`, `isRedirection`, `isClientError`, `isServerError`, `doesNotHaveHeader`, `hasLocation`, `hasCookie`, `hasNoEntity`, `hasLink`, `hasEntity`, `entity` |

`assertThat` on a `JsonObject` or `JsonArray` also offers the AssertJ `Map` or `List` assertions, and on a `ConstraintViolationException` the `Throwable` ones.
Each module also has an `InstanceOfAssertFactories` interface for `asInstanceOf`.
The Jakarta APIs have `provided` scope: bring your own version and implementation.

```java
assertThat(violations).hasViolation("email", Email.class);
assertThat(json).at("/address/city").isString("Paris");
assertThat(response).hasStatus(Response.Status.OK);
```

## Installation

No release has been published yet.
Releases will be on Maven Central, with a BOM to keep the module versions aligned:

```xml
<dependency>
  <groupId>io.github.dan323</groupId>
  <artifactId>assertj-jakarta-bom</artifactId>
  <version>${assertj-jakarta.version}</version>
  <type>pom</type>
  <scope>import</scope>
</dependency>
```

Import it in `dependencyManagement`, then depend on the modules you need with `test` scope.
See [releasing](RELEASING.md) for how releases are made.

## Compatibility

The modules need Java 17 or later and are built against the newest version of each row.

| Dependency                | Classpath or module path | OSGi          | Module                       |
|---------------------------|--------------------------|---------------|------------------------------|
| AssertJ                   | 3.19.0 to 3.27.7         | 3.27 or later | all                          |
| Jakarta Validation        | 3.0 and 3.1              | 3.1           | `assertj-jakarta-validation` |
| Jakarta JSON Processing   | 2.0 and 2.1              | 2.1           | `assertj-jakarta-json`       |
| Jakarta RESTful Web Services | 3.1 (see below) and 4.0 | 4.0         | `assertj-jakarta-ws-rs`      |

The OSGi column is what the bundle manifests require.
With Jakarta RESTful Web Services 3.1 and Jersey 3.1, `hasHeader` only finds a header if its name has the same case.
AssertJ 4 is not supported yet ([#17](https://github.com/dan323/assertj-jakarta/issues/17)).

CI only tests the newest versions; the older ones were checked by hand by running the tests against them.

## Contributing to AssertJ

The goal is to propose these modules to the AssertJ project. They follow its formatter, import order, license header and error message conventions.
On acceptance, the `io.github.dan323` group id and packages would move to `org.assertj`.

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
