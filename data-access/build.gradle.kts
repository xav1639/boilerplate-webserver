plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
    alias(libs.plugins.kotlinJpa)
}

dependencies {

    // todo - upgrade when springBoot is upgraded
    implementation("io.netty:netty-buffer") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-codec-base") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-codec-dns") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-common") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-handler") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-resolver") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-resolver-dns") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-transport") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("io.netty:netty-transport-native-unix-common") {
        version {
            strictly("4.2.13.Final")
        }
    }
    implementation("org.postgresql:postgresql") {
        version {
            strictly("42.7.11")
        }
    }

    // Spring Boot
    api(libs.springBootStarterDataJpa)
    api(libs.springBootStarterDataRedis)
    implementation(libs.springBootStarterLiquibase)

    // PostgreSQL Driver
    implementation(libs.postgresqlDriver)
}

tasks.bootJar {
    enabled = false
}
