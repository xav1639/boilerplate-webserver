package site.boilerplate.feature

import com.redis.testcontainers.RedisContainer
import dasniko.testcontainers.keycloak.KeycloakContainer
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.utility.DockerImageName
import org.testcontainers.utility.MountableFile

object TestContainers {
    val postgresContainer: PostgreSQLContainer<Nothing> =
        PostgreSQLContainer<Nothing>("postgres:18.0-alpine3.22")
            .apply {
                withDatabaseName("boilerplate-postgres-test")
                withUsername("test-user")
                withPassword("test-password")
                start()
            }

    val keycloakContainer: KeycloakContainer =
        KeycloakContainer("keycloak/keycloak:26.4.0")
            .withRealmImportFile("keycloak/boilerplate-functional-test-realm.json")
            .apply { start() }

    val redisContainer: RedisContainer =
        RedisContainer(
            DockerImageName
                .parse("redis:8.6.1-alpine3.23")
        ).apply {
            withCopyFileToContainer(
                MountableFile.forClasspathResource("redis/acl.conf"),
                "/etc/redis/acl.conf"
            )
            withCommand("redis-server", "--aclfile", "/etc/redis/acl.conf")
            start()
        }
}
