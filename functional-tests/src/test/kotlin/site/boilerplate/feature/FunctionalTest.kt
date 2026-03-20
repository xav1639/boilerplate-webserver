package site.boilerplate.feature

import io.lettuce.core.RedisClient
import io.restassured.RestAssured
import io.restassured.http.ContentType
import org.junit.jupiter.api.BeforeEach
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import site.boilerplate.Application

@SpringBootTest(
    classes = [Application::class],
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
abstract class FunctionalTest {
    @Autowired
    lateinit var redisClient: RedisClient

    @LocalServerPort
    private var port: Int = 0

    @Value($$"${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    lateinit var issuerUri: String

    @BeforeEach
    fun setup() {
        RestAssured.port = port
        RestAssured.baseURI = "http://localhost"

        // Reset request cache after a test completes
        redisClient
            .connect()
            .use {
                it.sync().flushdb()
            }
    }

    fun getAccessToken(): String =
        RestAssured
            .given()
            .contentType(ContentType.URLENC)
            .formParam("grant_type", "password")
            .formParam("client_id", "boilerplate-functional-test-client")
            .formParam("username", "badmin")
            .formParam("password", "password")
            .post("$issuerUri$KC_TOKEN_PATH")
            .body
            .jsonPath()
            .getString("access_token")

    companion object {
        private const val KC_BASE_PATH = "/realms/boilerplate-functional-test"
        private const val KC_TOKEN_PATH = "/protocol/openid-connect/token"

        /**
         * Your IDE might say this is unused, but it's 100% used
         */
        @JvmStatic
        @DynamicPropertySource
        fun configureProperties(registry: DynamicPropertyRegistry) {
            // Postgres
            registry.add("spring.datasource.hikari.jdbc-url") { TestContainers.postgresContainer.jdbcUrl }
            registry.add("spring.datasource.hikari.username") { TestContainers.postgresContainer.username }
            registry.add("spring.datasource.hikari.password") { TestContainers.postgresContainer.password }

            // Keycloak
            println("ports: ${TestContainers.keycloakContainer.portBindings.joinToString { it }}")
            println(
                "adding to registry: ${"http://localhost:${TestContainers.keycloakContainer.getMappedPort(
                    8080
                )}$KC_BASE_PATH"}"
            )
            registry.add("spring.security.oauth2.resourceserver.jwt.issuer-uri") {
                "http://localhost:${TestContainers.keycloakContainer.getMappedPort(8080)}$KC_BASE_PATH"
            }

            // Redis
            registry.add("spring.datasource.redis.port") { TestContainers.redisContainer.getMappedPort(6379) }
        }
    }
}
