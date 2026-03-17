package site.boilerplate.feature.security

import io.restassured.http.ContentType
import io.restassured.module.kotlin.extensions.Given
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import org.junit.jupiter.api.Test
import site.boilerplate.controller.Routes
import site.boilerplate.feature.FunctionalTest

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
    fun `Authenticated users also receive an error after too many requests`() {
        val accessToken = getAccessToken()

        repeat(20) {
            Given {
                contentType(ContentType.JSON)
                header("Authorization", "Bearer $accessToken")
            } When {
                get(Routes.HEALTH)
            } Then {
                statusCode(200)
            }
        }

        Given {
            contentType(ContentType.JSON)
            header("Authorization", "Bearer $accessToken")
        } When {
            get(Routes.HEALTH)
        } Then {
            statusCode(429)
        }
    }
}
