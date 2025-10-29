package site.boilerplate.controller.person

import io.kotest.matchers.collections.shouldBeIn
import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.Json
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.HttpStatus
import org.springframework.security.test.context.support.WithMockUser
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.repository.PersonRepository

@AutoConfigureMockMvc
@WebMvcTest(controllers = [PersonController::class])
class PersonControllerTest {
    @MockitoBean
    lateinit var personRepository: PersonRepository

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    @WithMockUser
    fun `I receive a valid response size when requesting all person entities`() {
        val persons =
            listOf(
                Person(providerId = "provider-id-1"),
                Person(providerId = "provider-id-2"),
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
    @WithMockUser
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

    @Test
    fun `I receive a 401 when I make a request for all persons without being authenticated`() {
        val response =
            mockMvc
                .perform(get(Routes.Person.ALL))
                .andReturn()
                .response

        response.status shouldBe HttpStatus.UNAUTHORIZED.value()
    }
}
