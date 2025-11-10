package site.boilerplate.feature.security

import io.restassured.http.ContentType
import io.restassured.module.kotlin.extensions.Given
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import org.junit.jupiter.api.Test
import org.springframework.test.annotation.DirtiesContext
import site.boilerplate.controller.Routes
import site.boilerplate.feature.FunctionalTest

@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class RateLimitingTest : FunctionalTest() {
    @Test
    fun `Anonymous users receive an error after too many requests`() {
        repeat(20) {
            When {
                get(Routes.HEALTH)
            } Then {
                statusCode(200)
            }
        }

        When {
            get(Routes.HEALTH)
        } Then {
            statusCode(429)
        }
    }

    @Test
    fun `Authenticated users have a different limit`() {
        val accessToken = getAccessToken()

        repeat(21) {
            Given {
                contentType(ContentType.JSON)
                header("Authorization", "Bearer $accessToken")
            } When {
                get(Routes.HEALTH)
            } Then {
                statusCode(200)
            }
        }
    }
}
