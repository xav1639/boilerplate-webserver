package site.boilerplate.controller.health

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.http.HttpStatus
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get

@WebMvcTest(controllers = [HealthCheckController::class])
class HealthCheckControllerTest {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun `I can get a valid response from the health check endpoint`() {
        val response = mockMvc
            .perform(get("/health"))
            .andReturn()
            .response

        response.status shouldBe HttpStatus.OK.value()
        response.contentAsString shouldBe "Hello, World!"
    }
}
