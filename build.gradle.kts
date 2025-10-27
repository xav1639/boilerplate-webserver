plugins {
    id("org.springframework.boot") version "3.5.6" apply false

    kotlin("plugin.jpa") version "2.2.20" apply false
}

ext {
    // Vulnerabilities in org.liquibase:liquibase-core: CVE-2025-48924
    set("commons-lang3.version", "3.19.0")
}

description = "Boilerplate Webserver"
