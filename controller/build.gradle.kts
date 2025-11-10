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
    implementation("org.springframework.boot:spring-boot-starter-cache")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.13")

    implementation("com.giffing.bucket4j.spring.boot.starter:bucket4j-spring-boot-starter:0.13.0")
    implementation("com.github.ben-manes.caffeine:caffeine:3.2.3")
    implementation("com.github.ben-manes.caffeine:jcache:3.2.3")

    // Test
    testImplementation("org.springframework.security:spring-security-test")
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
