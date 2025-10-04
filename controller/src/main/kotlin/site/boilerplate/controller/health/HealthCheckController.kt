package site.boilerplate.controller.health

import org.springframework.core.env.Environment
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping

@Controller
class HealthCheckController(
    private val environment: Environment
) {

    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<String> =
        ResponseEntity
            .status(HttpStatus.OK)
            .body(environment.getRequiredProperty("health-check.message"))
}
