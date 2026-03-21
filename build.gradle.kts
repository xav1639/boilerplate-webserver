plugins {
    alias(libs.plugins.springBoot) apply false
    alias(libs.plugins.kotlinJpa) apply false

    alias(libs.plugins.owasp)
}

ext {
    /**
     * Bug in 7.0.3 that fucks with HTTP Headers for non-authenticated routes
     *
     * todo - change this when next spring release upgrades relevant version
     */
    set("spring-security.version", "7.0.4")

    /**
     * jackson-core-3.0.4.jar: CVE-2026-29062
     * jackson-databind-3.0.4.jar: CVE-2026-29062
     *
     * todo - upgrade when either springBootStarterWeb or springdocOpenApiStarterWebMvcUi get upgraded
     */
    set("jackson.version", "3.1.0")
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
