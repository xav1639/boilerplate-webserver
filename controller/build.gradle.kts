plugins {
    id("common-conventions")
    id("org.springframework.boot")
}

dependencies {
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
