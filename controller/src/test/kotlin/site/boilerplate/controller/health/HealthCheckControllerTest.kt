package site.boilerplate.controller.health

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.HttpStatus
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import site.boilerplate.controller.Routes
import site.boilerplate.entity.ServerProperties
import site.boilerplate.repository.PersonRepository
import site.boilerplate.repository.ServerPropertiesRepository

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(controllers = [HealthCheckController::class])
class HealthCheckControllerTest {
    @MockitoBean
    lateinit var serverPropertiesRepository: ServerPropertiesRepository

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun `I can get a valid response from the health check endpoint`() {
        val response =
            mockMvc
                .perform(get(Routes.HEALTH))
                .andReturn()
                .response

        response.status shouldBe HttpStatus.OK.value()
        response.contentAsString shouldBe "Hello, World!"
    }

    @Test
    fun `The default message is returned when the repository returns an empty list`() {
        val response =
            mockMvc
                .perform(get(Routes.Health.DB))
                .andReturn()
                .response

        response.status shouldBe HttpStatus.OK.value()
        response.contentAsString shouldBe "No health check response message found in the `server_properties` table"
    }

    @Test
    fun `When the repository returns an entry, use its health check message`() {
        val mockServerProperties = ServerProperties(healthCheckResponseMessage = "I'm a db health check response!")

        `when`(serverPropertiesRepository.findAll())
            .thenReturn(listOf(mockServerProperties))

        val response =
            mockMvc
                .perform(get(Routes.Health.DB))
                .andReturn()
                .response

        response.status shouldBe HttpStatus.OK.value()
        response.contentAsString shouldBe "I'm a db health check response!"
    }
}
