package site.boilerplate.feature

import io.lettuce.core.RedisClient
import io.restassured.RestAssured
import io.restassured.http.ContentType
import org.junit.jupiter.api.BeforeEach
import org.springframework.beans.factory.annotation.Autowired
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
    @LocalServerPort
    private var port: Int = 0

    @Autowired
    lateinit var redisClient: RedisClient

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
            .post("${TestContainers.keycloakContainer.authServerUrl}${TOKEN_PATH}")
            .body
            .jsonPath()
            .getString("access_token")

    companion object {
        private const val TOKEN_PATH = "/realms/boilerplate-functional-test/protocol/openid-connect/token"

        @JvmStatic
        @DynamicPropertySource
        fun configureProperties(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.hikari.jdbc-url") { TestContainers.postgresContainer.jdbcUrl }
            registry.add("spring.datasource.hikari.username") { TestContainers.postgresContainer.username }
            registry.add("spring.datasource.hikari.password") { TestContainers.postgresContainer.password }

            registry.add("spring.security.oauth2.resourceserver.jwt.issuer-uri") {
                "${TestContainers.keycloakContainer.authServerUrl}/realms/boilerplate-functional-test"
            }

            registry.add("spring.security.oauth2.resourceserver.jwt.client-id") {
                "boilerplate-functional-test-client"
            }

            registry.add("spring.security.oauth2.resourceserver.jwt.audience") {
                "boilerplate-ui-audience"
            }

            registry.add("spring.datasource.redis.port") { TestContainers.redisContainer.getMappedPort(6379) }
        }
    }
}
