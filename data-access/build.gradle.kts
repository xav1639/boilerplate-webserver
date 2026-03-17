plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
    alias(libs.plugins.kotlinJpa)
}

dependencies {
    // Spring Boot
    api(libs.springBootStarterDataJpa)
    api(libs.springBootStarterDataRedis)
    implementation(libs.springBootStarterLiquibase)

    // PostgreSQL Driver
    implementation(libs.postgresqlDriver)
}

tasks.bootJar {
    enabled = false
}
