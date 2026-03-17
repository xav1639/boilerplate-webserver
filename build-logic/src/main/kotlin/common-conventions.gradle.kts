/**
 * You cannot access libs the same way in this file as you would in other modules
 *
 * See: https://docs.gradle.org/current/userguide/version_catalogs.html
 */
plugins {
    kotlin("jvm")
    kotlin("plugin.spring")
    kotlin("plugin.serialization")

    id("io.spring.dependency-management")
}

group = "site.boilerplate"
version = "1.7.2"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

val libs: VersionCatalog = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")
val mockitoAgent: Configuration = configurations.create("mockitoAgent")

dependencies {
    // Kotlin
    implementation(libs.findLibrary("kotlinReflect").get())
    implementation(libs.findLibrary("kotlinxSerializationJson").get())

    // Test
    testImplementation(libs.findLibrary("springBootStarterTest").get())
    testImplementation(libs.findLibrary("kotestAssertionsCore").get())
    testImplementation(libs.findLibrary("mockitoCore").get())

    // todo why?
    mockitoAgent(libs.findLibrary("mockitoCore").get()) {
        isTransitive = false
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.test {
    jvmArgs.add("-javaagent:${mockitoAgent.asPath}")
    useJUnitPlatform()
}
