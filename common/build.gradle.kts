plugins {
    id("common-conventions")
    id("org.springframework.boot")
}

dependencies {
    implementation("org.slf4j:slf4j-api")
}

tasks.bootJar {
    enabled = false
}
