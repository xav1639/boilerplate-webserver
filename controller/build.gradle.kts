plugins {
    id("common-conventions")
    id("org.springframework.boot")
}

dependencies {
    // Local sub-projects
    implementation(project(":data-access"))
    implementation(project(":common"))

    // Kotlin
    implementation(kotlin("reflect"))

    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.13")

    // Test
    testImplementation("org.springframework.security:spring-security-test")
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
