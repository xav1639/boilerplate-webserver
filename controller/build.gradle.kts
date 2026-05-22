plugins {
    id("common-conventions")

    alias(libs.plugins.springBoot)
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
    implementation("org.apache.tomcat.embed:tomcat-embed-core") {
        version {
            strictly("11.0.22")
        }
    }
    implementation("org.apache.tomcat.embed:tomcat-embed-websocket") {
        version {
            strictly("11.0.22")
        }
    }
    implementation("org.postgresql:postgresql") {
        version {
            strictly("42.7.11")
        }
    }
    implementation("org.webjars:swagger-ui") {
        version {
            strictly("5.32.5")
        }
    }

    // Local sub-projects
    implementation(project(":common"))
    implementation(project(":data-access"))

    // Spring Boot
    implementation(libs.springBootStarterWeb)
    implementation(libs.springBootStarterSecurity)
    implementation(libs.springBootStarterOauth2ResourceServer)
    implementation(libs.springBootStarterCache)
    implementation(libs.springDocOpenApiStarterWebMvcUi)

    // Bucket4J Core + Cache
    implementation(libs.bucket4jCore)
    implementation(libs.bucket4jLettuce)
    implementation(libs.bucket4jRedis)

    // Test
    testImplementation(libs.springBootStarterSecurityTest)
    testImplementation(libs.springBootStarterWebMvcTest)
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "site.boilerplate.Application")
    }
}
