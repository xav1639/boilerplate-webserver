plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
    alias(libs.plugins.kotlinJpa)
}

dependencies {
    // Spring Boot
    api(libs.springBootStarterDataJpa)

    // PostgreSQL Driver
    implementation(libs.postgresqlDriver)

    // Liquibase Schema Migration
    implementation(libs.liquibase)
}

tasks.bootJar {
    enabled = false
}
