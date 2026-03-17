package site.boilerplate.controller.person

import io.kotest.matchers.collections.shouldBeIn
import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.Json
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.HttpStatus
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.get
import site.boilerplate.controller.BaseWebMvcTest
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.repository.PersonRepository

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(controllers = [PersonController::class])
class PersonControllerTest : BaseWebMvcTest() {
    @MockitoBean
    lateinit var personRepository: PersonRepository

    @Test
    fun `I receive a valid response size when requesting all person entities`() {
        val persons =
            listOf(
                Person(providerId = "provider-id-1"),
                Person(providerId = "provider-id-2")
            )

        `when`(personRepository.findAll())
            .thenReturn(persons)

        val response =
            mockMvc
                .get(Routes.Person.ALL) {
                    with(jwt())
                }.andReturn()
                .response

        val personsResponse = Json.decodeFromString<List<Person>>(response.contentAsString)

        response.status shouldBe HttpStatus.OK.value()
        personsResponse.size shouldBe 2
        personsResponse.forEach {
            it.providerId shouldBeIn listOf("provider-id-1", "provider-id-2")
        }
    }

    @Test
    fun `I receive an empty response when requesting all persons and there are none`() {
        val response =
            mockMvc
                .get(Routes.Person.ALL) {
                    with(jwt())
                }.andReturn()
                .response

        val personsResponse = Json.decodeFromString<List<Person>>(response.contentAsString)

        response.status shouldBe HttpStatus.OK.value()
        personsResponse.size shouldBe 0
    }
}
