plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
}

dependencies {
    // Local sub-projects
    implementation(project(":common"))
    implementation(project(":data-access"))

    // Kotlin
    implementation(libs.kotlinReflect)

    // Spring Boot
    implementation(libs.springBootStarterWeb)
    implementation(libs.springBootStarterSecurity)
    implementation(libs.springBootStarterOauth2ResourceServer)
    implementation(libs.springBootStarterCache)
    implementation(libs.springDocOpenApiStarterWebMvcUi)

    // Rate Limiter and Cache
//    implementation(libs.springBootStarterBucket4j)
//    implementation(libs.caffeine)
//    // todo - do i need this? or is it pulled in with caffeine?
//    implementation("com.github.ben-manes.caffeine:jcache:3.2.3")

    // Test
    testImplementation(libs.springBootStarterSecurityTest)
    testImplementation(libs.springBootStarterWebMvcTest)
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
