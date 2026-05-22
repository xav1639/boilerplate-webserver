## [1.9.2](https://github.com/xav1639/boilerplate-webserver/compare/v1.9.1...v1.9.2) (2026-05-22)


### Bug Fixes

* **security:** update dependencies to newest versions ([5db62c2](https://github.com/xav1639/boilerplate-webserver/commit/5db62c206ee00b471b7f959d4da7a6fbde8093a7))

## [1.9.1](https://github.com/xav1639/boilerplate-webserver/compare/v1.9.0...v1.9.1) (2026-03-22)


### Bug Fixes

* **docker:** fixed broken docker build due to redis autowiring during CDS training ([1facbc5](https://github.com/xav1639/boilerplate-webserver/commit/1facbc5b8c013bc8635b8953b570cdc10cd50f6d))

# [1.9.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.8.1...v1.9.0) (2026-03-22)


### Bug Fixes

* **vulns:** upgrade jackson swagger lodash due to known vulnerabilities ([fbca437](https://github.com/xav1639/boilerplate-webserver/commit/fbca43727be44d4b1411ea568857d3d2d9649ffe))


### Features

* **spring:** upgrade spring again... ([b90a354](https://github.com/xav1639/boilerplate-webserver/commit/b90a354757b097d54fb028fe311e2db20e6412cf))

## [1.8.1](https://github.com/xav1639/boilerplate-webserver/compare/v1.8.0...v1.8.1) (2026-03-20)


### Bug Fixes

* **devdeps:** upgrade all dependencies in package.json ([dc9b112](https://github.com/xav1639/boilerplate-webserver/commit/dc9b1124dad1787608c350b9b36c45e55fe9ede5))

# [1.8.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.7.2...v1.8.0) (2026-03-20)


### Features

* **cache:** use custom Bucket4J implementation with Redis for caching ([34c7d7a](https://github.com/xav1639/boilerplate-webserver/commit/34c7d7a007ba069b624b2baf4f30e5be55d5764c))
* **deps:** upgrade all dependencies where applicable and centralize versions ([5705251](https://github.com/xav1639/boilerplate-webserver/commit/57052514c80158b778e5a968346087a92997898f))

## [1.7.2](https://github.com/xav1639/boilerplate-webserver/compare/v1.7.1...v1.7.2) (2026-01-30)


### Bug Fixes

* **deploy:** [BWA-50] Update name of registry/repository ([f9ed838](https://github.com/xav1639/boilerplate-webserver/commit/f9ed838ae8201c34c1d4a80757adba5579d4634e))

## [1.7.1](https://github.com/xav1639/boilerplate-webserver/compare/v1.7.0...v1.7.1) (2026-01-30)


### Bug Fixes

* **deploy:** [BWA-50] Checkout the most recent commit on main ([28de5f9](https://github.com/xav1639/boilerplate-webserver/commit/28de5f94ca9731508923c8050680e73594858908))

# [1.7.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.6.0...v1.7.0) (2026-01-30)


### Features

* **deploy:** [BWA-50] Push docker container to registry after release is created ([ee0ca5e](https://github.com/xav1639/boilerplate-webserver/commit/ee0ca5e1929878cdfa2ddf10654733b1ade9192f))

# [1.6.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.5.0...v1.6.0) (2026-01-13)


### Bug Fixes

* **spring:** [BWA-55] Upgrade to Spring Boot 3.5.9 ([303e2a0](https://github.com/xav1639/boilerplate-webserver/commit/303e2a039a5c034263394ac2050b710a35c3ec9f))
* **vulnerability:** [BWA-55] Upgrade tomcat and tmp ([4fc5baf](https://github.com/xav1639/boilerplate-webserver/commit/4fc5baf7fdd0b212c4e959a3c4ab61a2389202ce))
* **workflow:** [BWA-55] Upgrades GitHub Actions hook version in workflow files ([b900547](https://github.com/xav1639/boilerplate-webserver/commit/b9005479013cd482912523f97fa2286598281d57))


### Features

* **pnpm:** [BWA-55] Use pnpm instead of npm ([3cb8965](https://github.com/xav1639/boilerplate-webserver/commit/3cb8965c77f8cecec7c2012b41743900f6f6f0bf))

# [1.5.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.4.0...v1.5.0) (2025-11-10)


### Features

* **security:** [BWA-26] Strict HTTP Headers and Rate Limiting ([#27](https://github.com/xav1639/boilerplate-webserver/issues/27)) ([b877a7a](https://github.com/xav1639/boilerplate-webserver/commit/b877a7a4745af0b6b56cb42469be0378b8b1870a))

# [1.4.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.3.0...v1.4.0) (2025-11-09)


### Features

* **test:** [BWA-38] Run regression tests on weekly schedule and send results notification ([#26](https://github.com/xav1639/boilerplate-webserver/issues/26)) ([7dfd5e5](https://github.com/xav1639/boilerplate-webserver/commit/7dfd5e51f129625a36d56ad11f5dc00b6b0ce7a1))

# [1.3.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.2.4...v1.3.0) (2025-11-09)


### Features

* **workflow:** [BWA-22] Adds notification for OWASP results and improves format of release message ([#25](https://github.com/xav1639/boilerplate-webserver/issues/25)) ([384e700](https://github.com/xav1639/boilerplate-webserver/commit/384e7000608744983b73a8e43cd39395f9587e1f))

## [1.2.4](https://github.com/xav1639/boilerplate-webserver/compare/v1.2.3...v1.2.4) (2025-11-08)


### Bug Fixes

* **workflow:** [BWA-22] Adds read permissions so SARIF upload has access ([#23](https://github.com/xav1639/boilerplate-webserver/issues/23)) ([524d88f](https://github.com/xav1639/boilerplate-webserver/commit/524d88faa6b8c4c008f61d50767700ba719059b0))

## [1.2.3](https://github.com/xav1639/boilerplate-webserver/compare/v1.2.2...v1.2.3) (2025-11-08)


### Bug Fixes

* **workflow:** [BWA-22] Adds SARIF file to GitHub after OWASP check finishes ([#22](https://github.com/xav1639/boilerplate-webserver/issues/22)) ([01bcc1c](https://github.com/xav1639/boilerplate-webserver/commit/01bcc1ce2f02d3e36a3abe7ca71a824848c7b6a0))

## [1.2.2](https://github.com/xav1639/boilerplate-webserver/compare/v1.2.1...v1.2.2) (2025-11-08)


### Bug Fixes

* **workflow:** [BWA-22] Increase heap size during gradle tasks ([#21](https://github.com/xav1639/boilerplate-webserver/issues/21)) ([9711093](https://github.com/xav1639/boilerplate-webserver/commit/9711093db9ea1a494b42e21d9a491edd0a3baa5a))

## [1.2.1](https://github.com/xav1639/boilerplate-webserver/compare/v1.2.0...v1.2.1) (2025-11-08)


### Bug Fixes

* **workflow:** [BWA-22] Add NVD API Key to dependency check step ([#20](https://github.com/xav1639/boilerplate-webserver/issues/20)) ([d5cae87](https://github.com/xav1639/boilerplate-webserver/commit/d5cae877799aba28076900ead03a39d75dbc869a))

# [1.2.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.1.0...v1.2.0) (2025-11-08)


### Features

* **workflow:** [BWA-22] Adds OWASP dependency vulnerability scanning workflow ([#19](https://github.com/xav1639/boilerplate-webserver/issues/19)) ([38dfa4c](https://github.com/xav1639/boilerplate-webserver/commit/38dfa4cc385ee9507be88e76253d6008ee56b946))

# [1.1.0](https://github.com/xav1639/boilerplate-webserver/compare/v1.0.0...v1.1.0) (2025-11-06)


### Features

* **notifications:** [BWA-42] Sends success/failure messages after a release is created ([#15](https://github.com/xav1639/boilerplate-webserver/issues/15)) ([2139800](https://github.com/xav1639/boilerplate-webserver/commit/2139800911718325e3278057713ddc46ab1c8187))

# 1.0.0 (2025-11-05)


### Build System

* **versioning:** [BWA-18] Includes a workflow for generating github releases/versioning ([#8](https://github.com/xav1639/boilerplate-webserver/issues/8)) ([ea20cf0](https://github.com/xav1639/boilerplate-webserver/commit/ea20cf0abdca865f845042c6ace9565becad2532))


### Features

* **auth:** [BWA-3] Keycloak, Dev Scripts, Local Data, Functional Tests ([#4](https://github.com/xav1639/boilerplate-webserver/issues/4)) ([f6fb8db](https://github.com/xav1639/boilerplate-webserver/commit/f6fb8db8cf345c7c96a75f64c6a7997e1e207254))
* **build:** [BWA-2] Gradle/Dependency configruation, health check endpoint, and README.md ([3d13455](https://github.com/xav1639/boilerplate-webserver/commit/3d13455cda2fb23a53f7f3964fbde7fb994c29b1))
* **build:** [BWA-4] Local dev build script, JPA integration, Liquibase migrations, Banner ([#2](https://github.com/xav1639/boilerplate-webserver/issues/2)) ([45c124b](https://github.com/xav1639/boilerplate-webserver/commit/45c124bf9ac686e518a3b828804de89803597a4d))
* **logging:** [BWA-7] Added logging extension function ([#3](https://github.com/xav1639/boilerplate-webserver/issues/3)) ([8bbb416](https://github.com/xav1639/boilerplate-webserver/commit/8bbb41654b7932526d3ce4f6e83f32015a2b5dea))
* **pre-commit:** [BWA-36] pre-commit hooks for ktlint, detekt, and conventional commits ([#5](https://github.com/xav1639/boilerplate-webserver/issues/5)) ([d01370f](https://github.com/xav1639/boilerplate-webserver/commit/d01370f429bd5fbc539d40316c2c7933a88fc719))


### BREAKING CHANGES

* **versioning:** Commits prior to this change will not generate any releases or changelogs
