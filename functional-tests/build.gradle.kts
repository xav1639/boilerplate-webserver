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
