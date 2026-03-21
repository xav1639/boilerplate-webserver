plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
}

dependencies {
    /**
     * swagger-ui-5.32.0.jar: swagger-ui-bundle.js: CVE-2025-15599, CVE-2026-0540
     * swagger-ui-5.32.0.jar: swagger-ui-es-bundle.js: CVE-2025-15599, CVE-2026-0540
     *
     * todo - upgrade when springDocOpenApiStarter is upgraded
     */
    implementation("org.webjars:swagger-ui") {
        version {
            strictly("5.32.1")
        }
    }

    // Local sub-projects
    implementation(project(":common"))
    implementation(project(":data-access"))

    // Spring Boot
    implementation(libs.springBootStarterWeb)
    implementation(libs.springBootStarterSecurity)
    implementation(libs.springBootStarterOauth2ResourceServer)
    implementation(libs.springBootStarterCache)
    implementation(libs.springDocOpenApiStarterWebMvcUi)

    // Bucket4J Core + Cache
    implementation(libs.bucket4jCore)
    implementation(libs.bucket4jLettuce)
    implementation(libs.bucket4jRedis)

    // Test
    testImplementation(libs.springBootStarterSecurityTest)
    testImplementation(libs.springBootStarterWebMvcTest)
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
