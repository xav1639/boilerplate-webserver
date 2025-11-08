plugins {
    `kotlin-dsl`

    id("org.springframework.boot") version "3.5.6" apply false
    kotlin("plugin.jpa") version "2.2.20" apply false

    id("org.owasp.dependencycheck") version "12.1.8"
}

ext {
    // Vulnerabilities in org.liquibase:liquibase-core: CVE-2025-48924
    set("commons-lang3.version", "3.19.0")
}

description = "Boilerplate Webserver"

dependencies {
    implementation("org.owasp:dependency-check-gradle:12.1.8")
}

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
