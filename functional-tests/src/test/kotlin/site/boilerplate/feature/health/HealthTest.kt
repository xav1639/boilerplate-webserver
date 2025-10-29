package site.boilerplate.feature.health

import io.kotest.matchers.shouldBe
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import org.junit.jupiter.api.Test
import site.boilerplate.controller.Routes
import site.boilerplate.feature.FunctionalTest

class HealthTest : FunctionalTest() {
    @Test
    fun `I can make a request to the health check endpoint unauthenticated`() {
        When {
            get(Routes.HEALTH)
        } Then {
            statusCode(200)

            val responseBody =
                this
                    .extract()
                    .response()
                    .body
                    .asString()

            responseBody shouldBe "Hello, World!"
        }
    }
}
