plugins {
    id("common-conventions")
    id("org.springframework.boot")

    kotlin("plugin.jpa") version "2.2.20"
}

dependencies {
    // Spring Boot
    api("org.springframework.boot:spring-boot-starter-data-jpa")

    // PostgreSQL Driver
    implementation("org.postgresql:postgresql:42.7.8")

    // Liquibase Schema Migration
    implementation("org.liquibase:liquibase-core:5.0.1")
    constraints {
        implementation("org.apache.commons:commons-lang3:3.19.0") {
            because("CVE fix - Liquibase bundles vulnerable version")
        }
    }
}

tasks.bootJar {
    enabled = false
}
