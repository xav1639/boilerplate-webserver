plugins {
    alias(libs.plugins.springBoot) apply false
    alias(libs.plugins.kotlinJpa) apply false

    alias(libs.plugins.owasp)
}

ext {
    /**
     * dependency version overrides go here
     */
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
