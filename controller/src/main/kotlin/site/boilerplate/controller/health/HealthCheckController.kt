package site.boilerplate.controller.health

import org.springframework.core.env.Environment
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import site.boilerplate.repository.ServerPropertiesRepository

@Controller
class HealthCheckController(
    private val environment: Environment,
    private val serverPropertiesRepository: ServerPropertiesRepository
) {

    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<String> =
        ResponseEntity
            .status(HttpStatus.OK)
            .body(environment.getRequiredProperty("health-check.message"))

    @GetMapping("/health/db")
    fun dbHealthCheck(): ResponseEntity<String> =
        ResponseEntity
            .status(HttpStatus.OK)
            .body(
                serverPropertiesRepository
                    .findAll()
                    .firstOrNull()
                    ?.healthCheckResponseMessage
                    ?: "No health check response message found in the `server_properties` table"
            )
}
