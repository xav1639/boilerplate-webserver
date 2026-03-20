package site.boilerplate.feature

import org.testcontainers.containers.GenericContainer
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.containers.wait.strategy.Wait
import org.testcontainers.utility.MountableFile
import java.time.Duration

object TestContainers {
    val postgresContainer: PostgreSQLContainer<Nothing> =
        PostgreSQLContainer<Nothing>("postgres:18.0-alpine3.22")
            .apply {
                withDatabaseName("boilerplate-postgres-test")
                withUsername("test-user")
                withPassword("test-password")
                start()
            }

    val keycloakContainer: GenericContainer<*> =
        GenericContainer("keycloak/keycloak:26.5.0")
            .withCommand("start-dev", "--import-realm")
            .withCopyFileToContainer(
                MountableFile.forClasspathResource(
                    "keycloak/boilerplate-functional-test-realm.json",
                    "0644".toInt(8)
                ),
                "/opt/keycloak/data/import/boilerplate-functional-test-realm.json"
            ).withEnv("KC_BOOTSTRAP_ADMIN_USERNAME", "admin")
            .withEnv("KC_BOOTSTRAP_ADMIN_PASSWORD", "P@55w0rD!")
            .withEnv("KC_HEALTH_ENABLED", "true")
            .withExposedPorts(8080, 9000)
            .waitingFor(
                Wait
                    .forHttp("/health/started")
                    .forPort(9000)
                    .withStartupTimeout(Duration.ofMinutes(2))
            ).apply { start() }

    val redisContainer: GenericContainer<*> =
        GenericContainer("redis:8.6.1-alpine3.23")
            .withExposedPorts(6379)
            .waitingFor(
                Wait.forLogMessage(
                    ".*Ready to accept connections.*\\n",
                    1
                )
            ).withCopyFileToContainer(
                MountableFile.forClasspathResource("redis/acl.conf"),
                "/etc/redis/acl.conf"
            ).withCommand("redis-server", "--aclfile", "/etc/redis/acl.conf")
            .apply { start() }
}
