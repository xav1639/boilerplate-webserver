plugins {
    id("common-conventions")
    id("org.springframework.boot")

    kotlin("plugin.jpa")
}

dependencies {
    // Local sub-projects
    implementation(project(":controller"))
    implementation(project(":data-access"))

    // Spring Boot
    testImplementation("org.springframework.boot:spring-boot-starter-test")

    // Test
    testImplementation("io.rest-assured:kotlin-extensions")
    testImplementation("io.rest-assured:rest-assured")
    testImplementation("org.testcontainers:postgresql:1.21.3")
    constraints {
        testImplementation("org.apache.commons:commons-compress:1.28.0") {
            because("Vulnerabilities in org.testcontainers:junit-jupiter: CVE-2024-25710 CVE-2024-26308")
        }
    }

    // Test Containers
    testImplementation("com.github.dasniko:testcontainers-keycloak:3.9.0")
    testImplementation("org.testcontainers:junit-jupiter:1.21.3")
}

tasks.bootJar {
    enabled = false
}
