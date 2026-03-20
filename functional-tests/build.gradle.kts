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

    // Test
    testImplementation(libs.bucket4jLettuce)
    testImplementation(libs.restAssured)
    testImplementation(libs.restAssuredKotlinExtensions)

    // Test Containers
    testImplementation(libs.testContainersJunit)
    testImplementation(libs.testContainersPostgres)
}

tasks.bootJar {
    enabled = false
}
