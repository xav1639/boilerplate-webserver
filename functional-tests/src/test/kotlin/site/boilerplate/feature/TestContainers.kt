package site.boilerplate.feature

import dasniko.testcontainers.keycloak.KeycloakContainer
import org.testcontainers.containers.PostgreSQLContainer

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
}
