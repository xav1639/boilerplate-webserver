<h1 align="center">Boilerplate Webserver</h1>
<p align="center">
  <img src="https://media1.tenor.com/m/SgZjVlpBogAAAAAd/xd.gif"  alt="skeleton dancing"/>
</p>
<hr />

**NOTE:** This application was written in a Unix environment. It is the nature of Gradle that we should be able to execute code similarly regardless of environment using the wrapper Gradle scripts, however I have never tested functionality in a Windows so results may vary.

## Pre-requisites

### Technology Used
This project is expecting you to be using the following versions:

| Service Type           | Service Name   | Version   |
|------------------------|----------------|-----------|
| Build Tool             | Gradle         | 9.1.0     |
| Language(s)            | Kotlin/Java    | 2.2.20/21 |
| Framework              | Spring Boot    | 3.5.6     |
| Database               | PostgreSQL     | 17.6      |
| Schema Migration       | Liquibase      | 5.0.0     |
| Continuous Integration | Github Actions | N/A       |
| Continuous Deployment  | Github Actions | N/A       |

Newer versions of the above dependencies may be compatible, but no guarantees

### Environment
Add the following to your `.bashrc` file (or equivalent), substituting actual pathes where applicable:
```shell
export BWA_PATH="/path/to/this/dir"
```

You'll need to set up a data source, run the following command to configure your local environments PostgreSQL Docker container:
```shell
./scripts/dev/build_local_env.sh
```

If you don't have Docker installed, follow the directions here to download docker on your system: https://docs.docker.com/engine/install/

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

## Usage
This server is intended to act as a starting point for other projects. You may interact with the limited number of
endpoints provided in the boilerplate project, however functionality is going to be extremely limited. To get the most 
use out of this codebase, you should fork it and make it your own.
