plugins {
    id("common-conventions")
    id("org.springframework.boot")

    kotlin("plugin.jpa")
}

dependencies {
    // Spring Boot
    api("org.springframework.boot:spring-boot-starter-data-jpa")

    // PostgreSQL Driver
    implementation("org.postgresql:postgresql:42.7.8")

    // Liquibase Schema Migration
    implementation("org.liquibase:liquibase-core:5.0.1")
}

tasks.bootJar {
    enabled = false
}
