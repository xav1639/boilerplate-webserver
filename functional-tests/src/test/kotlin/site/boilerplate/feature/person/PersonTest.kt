package site.boilerplate.feature.person

import io.kotest.matchers.shouldBe
import io.restassured.http.ContentType
import io.restassured.module.kotlin.extensions.Extract
import io.restassured.module.kotlin.extensions.Given
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import kotlinx.serialization.json.Json
import org.junit.jupiter.api.Test
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.feature.FunctionalTest

class PersonTest : FunctionalTest() {
    @Test
    fun `I can retrieve all persons with a valid JWT token`() {
        val accessToken = getAccessToken()

        val response =
            Given {
                contentType(ContentType.JSON)
                header("Authorization", "Bearer $accessToken")
            } When {
                get(Routes.Person.ALL)
            } Then {
                statusCode(200)
            } Extract {
                asString()
            }

        val personsList =
            Json
                .decodeFromString<List<Person>>(response)

        personsList.size shouldBe 2
    }
}
