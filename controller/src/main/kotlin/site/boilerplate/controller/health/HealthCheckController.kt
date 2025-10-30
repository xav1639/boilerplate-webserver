package site.boilerplate.controller.health

import org.springframework.core.env.Environment
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import site.boilerplate.controller.Routes
import site.boilerplate.logging.logger
import site.boilerplate.repository.ServerPropertiesRepository

@RestController
class HealthCheckController(
    private val environment: Environment,
    private val serverPropertiesRepository: ServerPropertiesRepository
) {
    @GetMapping(Routes.HEALTH)
    fun healthCheck(): ResponseEntity<String> {
        logger.info("Received health check request")

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(environment.getRequiredProperty("health-check.message"))
    }

    @GetMapping(Routes.Health.DB)
    fun dbHealthCheck(): ResponseEntity<String> {
        logger.info("Received db health check request")

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(
                serverPropertiesRepository
                    .findAll()
                    .firstOrNull()
                    ?.healthCheckResponseMessage
                    ?: "No health check response message found in the `server_properties` table"
            )
    }

    companion object {
        private val logger = logger()
    }
}
