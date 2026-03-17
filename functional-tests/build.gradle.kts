plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
    alias(libs.plugins.kotlinJpa)
}

dependencies {
    // Local sub-projects
    implementation(project(":common"))
    implementation(project(":controller"))
    implementation(project(":data-access"))

    // Spring Boot todo - delete this and see if it works i dont think that it's needed see common conventions
    testImplementation(libs.springBootStarterTest)

    // Test
    testImplementation(libs.bucket4jLettuce)
    testImplementation(libs.restAssured)
    testImplementation(libs.restAssuredKotlinExtensions)

    // Test Containers
    testImplementation(libs.testContainersJunit)
    testImplementation(libs.testContainersKeycloak)
    testImplementation(libs.testContainersPostgres)
    testImplementation(libs.testContainersRedis)
}

tasks.bootJar {
    enabled = false
}
