# Releasing

All modules are released together, with the same version, by the [Release workflow](.github/workflows/release.yml).

## One-time setup

1. In the [Central Portal](https://central.sonatype.com), check that the `io.github.dan323` namespace is verified and generate a user token.
2. Create a GPG key and publish its public part, so that Maven Central can check the signatures:

   ```shell
   gpg --full-generate-key
   gpg --keyserver keyserver.ubuntu.com --send-keys <key id>
   ```

3. Add the repository secrets. Each command asks for the value or reads it from the pipe, so it does not end up in the shell history:

   ```shell
   gh secret set CENTRAL_USERNAME   # user name of the token
   gh secret set CENTRAL_PASSWORD   # password of the token
   gh secret set GPG_PASSPHRASE
   gpg --armor --export-secret-keys <key id> | gh secret set GPG_PRIVATE_KEY
   ```

## Snapshots

Enable snapshots for the namespace in the Central Portal, then let every push to `main` publish one:

```shell
gh variable set PUBLISH_SNAPSHOTS --body true
```

## Major versions

Minor and patch releases must be binary compatible with the previous release, or the build fails.
Before merging a breaking change, set the version to the next major one, in the same pull request or an earlier one:

```shell
./mvnw versions:set -DnewVersion=<major>.0.0-SNAPSHOT -DgenerateBackupPoms=false
```

## Releases

Run the workflow on `main`:

```shell
gh workflow run release.yml --ref main
```

The release plugin drops `-SNAPSHOT` from the version, tags `v<version>`, publishes it and moves `main` to the next patch version.
The workflow then creates the GitHub release, with notes generated from the merged pull requests.
Finally, it writes the new version to the README and the root POM, and publishes the guides again.
The guides of a release show its version, and those of `main` the latest release, taken from the root POM.

The site has the user guides of every release, under its version, and those of `main`, under `latest-snapshot`.
It is rebuilt from the `v*` tags each time, so do not delete or move a tag: its guides would disappear or change.
To correct the guide of a release, create a `docs-<version>` branch from its tag, and build it instead of the tag in the Antora playbooks, as for 0.1.0.

A version published to Maven Central cannot be changed or removed.
If the workflow fails after pushing the tag, check in the Central Portal whether the version was published before releasing again.
