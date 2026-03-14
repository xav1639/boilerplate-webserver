plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
}

dependencies {
    implementation(libs.slf4jApi)
}

tasks.bootJar {
    enabled = false
}
