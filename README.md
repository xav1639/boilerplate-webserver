<h1 align="center">Boilerplate Webserver</h1>
<p align="center">
  <img src="https://media.tenor.com/nEF800vPQh8AAAAi/naruto-run-peepo.gif"  alt="skeleton dancing"/>
</p>
<h4 align="center">
Spring Boot - Kotlin - Gradle: Quick Start
</h4>
<hr />

**NOTE:** This application was written in a Unix environment. It is the nature of Gradle that we should be able to 
execute code similarly regardless of environment using the wrapper Gradle scripts, however I have never tested 
functionality in a Windows environment so results may vary.

## Table of Contents
<!-- TOC -->
  * [Table of Contents](#table-of-contents)
  * [Pre-requisites](#pre-requisites)
    * [Technology Used](#technology-used)
    * [Environment](#environment)
    * [Schema Migrations](#schema-migrations)
  * [Usage](#usage)
  * [Configuration](#configuration)
    * [Container Registry](#container-registry)
    * [Discord Notifications](#discord-notifications)
    * [CORS configuration](#cors-configuration)
  * [Building and Running](#building-and-running)
    * [Build](#build)
    * [Run](#run)
    * [KeyCloak](#keycloak)
  * [Testing & Development](#testing--development)
    * [GitHub Workflows](#github-workflows)
    * [Commits](#commits)
      * [Releases](#releases)
      * [Pre-Commit Hooks](#pre-commit-hooks)
    * [Functional Tests](#functional-tests)
    * [Test Users](#test-users)
    * [Testing endpoints from the CLI](#testing-endpoints-from-the-cli)
    * [Scripts](#scripts)
      * [authenticated_curl.sh](#authenticated_curlsh)
      * [build_local_env.sh](#build_local_envsh)
      * [reset_db.sh](#reset_dbsh)
    * [Swagger Documentation](#swagger-documentation)
<!-- TOC -->

## Pre-requisites

### Technology Used
This project is expecting you to be using the following versions:

| Service Type           | Service Name   | Version   |
|------------------------|----------------|-----------|
| Build Tool             | Gradle         | 9.1.0     |
| Language(s)            | Kotlin/Java    | 2.3.10/21 |
| Framework              | Spring Boot    | 4.0.6     |
| Database               | PostgreSQL     | 18.0      |
| Schema Migration       | Liquibase      | 5.0.1     |
| OAuth2.0 Server        | Keycloak       | 26.4.0    |
| Linter                 | Ktlint         | 1.7.1     |
| Code Analysis          | Detekt         | 1.23.7    |
| Package Manager        | pnpm           | 10.32.1   |
| API Documentation      | OpenAPI        | 3.1.0     |
| Continuous Integration | Github Actions | N/A       |
| Continuous Deployment  | Github Actions | N/A       |

Newer versions of the above dependencies may be compatible, but no guarantees

### Environment
Add the following to your `.bashrc` file (or equivalent), substituting actual paths where applicable:
```shell
export BWA_PATH="/path/to/this/dir"
```

You'll need to set up a data source, run the following command to configure your local environments PostgreSQL Docker container:
```shell
./scripts/dev/build_local_env.sh
```

If you don't have Docker installed, follow the directions here to download docker on your system: https://docs.docker.com/engine/install/

### Schema Migrations
This project uses Liquibase to manage schema migrations. Liquibase was chosen over other tools for its database agnostic
language options (XML, YAML, JSON, and SQL are available) for managing DDL changes. Should future developers decide that
PostgreSQL is not right for their project, Liquibase allows for a seamless transition between data sources. In addition
to DB agnostic language options, Liquibase also does a fine job at handling multiple data source.

The main schema migration file is located at `$BWA_PATH/data-access/src/main/resources/db/changelog/db.changelog-sql.yaml`

The important piece of the main changelog file is this:
```yaml
  - includeAll:
      path: db/changelog/sql
```
This tells Liquibase to scan the `db/changelog/sql` (relative to the main classpath of the data-source subproject) 
directory for all migration scripts. Liquibase will read this directory in alphabetical order to determine which 
migrations need to be run.

To maintain parity with the pattern already set up and to avoid any conflicts with other developers, you should name
your migration scripts in the following format: `<current unix timestamp>-<feature description>.yaml`. The ID for your
changeset should be the same as the name of the file. 

For example, here is a snippet of `1759810261-server-properties.yaml`:
```yaml
databaseChangeLog:
  - changeSet:
      id: 1759810261-server-properties
```

## Usage
This server is intended to act as a starting point for other projects. You may interact with the limited number of
endpoints provided in the boilerplate project, however functionality is going to be extremely limited. To get the most
use out of this codebase, you should fork it and make it your own.

## Configuration
In order to customize this application to suit your needs, there is some customization required to transition from a
`boilerplate-webserver` to `your-very-own-webserver`. Follow the instructions outlined in this section to configure this
project in your own environment.

### Container Registry
This project uses Docker to build and deploy container images to a Docker Registry when a new release is published. This
is handled via GitHub Actions (see `release.yaml`). The Boilerplate Webserver was written to deploy to Digital Ocean 
Container Registry, but swapping to a different container registry should be fairly straight forward. Refer to the 
[Docker Login GitHub Actions documentation](https://github.com/docker/login-action) for provider specific instructions.

For this to work correctly, you'll need to add the following secrets to your GitHub repository:
* `CONTAINER_REGISTRY_ACCESS_TOKEN`: This is the API access token needed to access the container registry
* `CONTAINER_REGISTRY_URL`: The URL for the container registry
* `CONTAINER_REGISTRY_NAME`: The name of your container registry that you'd like to upload images to

**NOTE:** You may also need to adjust the Docker push action as well. For example, the `tags` property is configured to 
what Digital Ocean is expecting, but your Container Registry might expect different.

### Discord Notifications
Discord notifications are configured to be sent during the following events:
* A new release is created (`.github/workflows/release.yaml`)
* OWASP Dependency check weekly run (`.github/workflows/security.yaml`)

If you'd like to continue using Discord notifications, you must configure the following environment variables as secrets
in your new GitHub repository:
* `DISCORD_BOT_TOKEN`: Access token configured in the bot settings of any application in the discord developer portal
* `DISCORD_CHANNEL_ID`: Channel ID for the channel that you would like to send notifications in

If you chose not to use Discord notifications, simply remove the relevant steps in the release workflow file.

### CORS configuration
HTTP headers are configured in `WebSecurityConfig.kt`. Out of the box, you'll have some problems without adding your
domain to the allowed-origins property. This can be applied by setting the following property in `application.yaml`:
```
cors:
  allowed-origins: https://yourdomainname.com
```

## Building and Running

### Build
On Linux/macOS, run the following command to test and build the project:
```shell
./gradlew build
```

### Run
Run the following to execute the resulting JAR:
```shell
java -jar $BWA_PATH/controller/build/libs/controller-<version number>.jar
```

### KeyCloak
If you need to change the default settings or want to customize your environment, the KeyCloak UI can be accessed at: http://localhost:7080

## Testing & Development

### GitHub Workflows
Workflow jobs can be added to `.github/workflows`. The following are currently configured:
1. `code_quality.yaml`: Runs ktlint, detekt, and gitleaks on all Kotlin files
2. `regression.yaml`: Runs all tests on a weekly schedule. Currently configured to run some time on Sunday depending on where you live
3. `release.yaml`: Uses semantic releases to increment the project version and publish a release when a PR is merged into `main`. Also sends a Discord notification on success/failure
4. `tests.yaml`: Runs unit and functional tests when a PR is opened
5. `security.yaml`: Runs an OWASP vulnerability check on the repositories dependencies

### Commits
Commit messages must follow the [conventional commits](https://www.conventionalcommits.org/en/v1.0.0) specification

To make this easier to do, you may use `git cz`/`npx cz` and follow prompts. If using a ticketing system, use the ticket 
number as the issue number.

#### Releases
Releases are managed via the `semantic-release` library. If you follow conventional commits as specified above, semantic 
releases will appropriately interpret commit messages and update versions and create releases as necessary.

For example, if I merge a PR into the main branch and the merge commit includes breaking changes, the major version of 
the project will be incremented. Something like a feature with no breaking changes will only invoke a minor revision 
change.

For more on semantic releases, refer to their well written [GitHub Documentation](https://github.com/semantic-release/semantic-release)

#### Pre-Commit Hooks
Pre-Commit hooks are executed using the [pre-commit framework](https://pre-commit.com/) and configuration can be managed in
`./.pre-commit-config.yaml` file. Any relevant scripts can be found in `./scripts/ci/`

`pre-commit` is a python package that can be installed using the following:
```shell
pipx install pre-commit
```

You must have `ktlint` and `detekt` installed. On Linux, run the following to install:
```shell
curl -sSLO https://github.com/pinterest/ktlint/releases/download/1.7.1/ktlint && chmod a+x ktlint && sudo mv ktlint /usr/local/bin/
```
```shell
sdk install detekt
```

Verify the installation of the above using:
```shell
pre-commit --version
ktlint --version
detekt-cli --version
```

In addition to linting kotlin files, commit messages must follow the [conventional commits](https://www.conventionalcommits.org/en/v1.0.0/) specification.

We'll need to install some node packages to get the commit linter functional:
```shell
pnpm install
```

Once the above packages are installed, generate the appropriate Git hooks by running the following:
```shell
pre-commit install
pre-commit install --hook-type commit-msg
```

### Functional Tests
Functional tests start an actual instance of the controller with a live database and data. The functional tests 
leverage JUnit5, Jupiter, Spring Boot Tests, RestAssured, and Testcontainers to allow for a dynamic and accurate 
environment. 

Add functional tests by adding test classes to the `functional-tests/src/test` directory. In general, the functional 
tests should follow this general pattern:
```kotlin
@Test
fun `I can retrieve all persons with a valid JWT token`() {
    val accessToken = getAccessToken()

    val response = Given {
        contentType(ContentType.JSON)
        header("Authorization", "Bearer $accessToken")
    } When {
        get(Routes.Person.ALL)
    } Then {
        statusCode(200)
    } Extract {
        asString()
    }

    val personsList = Json
        .decodeFromString<List<Person>>(response)

    personsList.size shouldBe 2
}
```

### Test Users
There are two default users that are autopopulated to assist with testing during local development. One user is an admin
and the other is a readonly user

| Username | Password |
|----------|----------|
| badmin   | password |
| brain    | password |

### Testing endpoints from the CLI
During development, it might not be convenient to spin up a frontend. In order to interact with the API as an 
authenticated user, you must enter your username and password, retrieve an authentication code from the main OAuth2.0 
provider, redeem it for an access token, then use that token as a Bearer Token when sending requests to the API. 

To alleviate this headache, you may use `./scripts/dev/authorized_curl.sh` to auto-authenticate as an admin user:
```shell
./scripts/dev/authorized_curl.sh -X POST 'http://localhost:8080/my/path'
```

### Scripts
Scripts are located in the `$BWA_PATH/scripts` folder. 

#### authenticated_curl.sh
Allows you to send requests to the API as an authenticated admin user
```shell
./scripts/dev/authenticated_curl.sh -X GET 'http://localhost:8080/my/path'
```

#### build_local_env.sh
Builds your local environment including creating docker containers used by the API
```shell
./scripts/dev/build_local_env.sh
```

#### reset_db.sh
Resets your database to clear all data. Useful when creating/testing new migrations, and you need to revert some changes
```shell
./scripts/dev/reset_db.sh
```

### Swagger Documentation
Swagger documentation is available at `http://localhost:8080/swagger-ui/index.html`
