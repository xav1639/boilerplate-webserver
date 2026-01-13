plugins {
    id("org.springframework.boot") version "3.5.9" apply false
    kotlin("plugin.jpa") version "2.2.20" apply false

    id("org.owasp.dependencycheck") version "12.1.8"
}

ext {
    // Vulnerabilities in org.liquibase:liquibase-core: CVE-2025-48924
    set("commons-lang3.version", "3.19.0")

    // Vulnerabilities in org.springframework.boot > log4j-api: CVE-2025-68161
    set("log4j2.version", "2.25.3")
}

description = "Boilerplate Webserver"

configure<org.owasp.dependencycheck.gradle.extension.DependencyCheckExtension> {
    formats = listOf("HTML", "JSON", "SARIF")

    failBuildOnCVSS = 7.0f

    nvd {
        apiKey = System.getenv("NVD_API_KEY")
        delay = 4000
    }

    failOnError = true
    showSummary = true

    skipTestGroups = false
}
