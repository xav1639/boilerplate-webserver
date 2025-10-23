package site.boilerplate.controller.health

import org.springframework.core.env.Environment
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import site.boilerplate.logging.logger
import site.boilerplate.repository.PersonRepository
import site.boilerplate.repository.ServerPropertiesRepository

@Controller
class HealthCheckController(
    private val environment: Environment,
    private val serverPropertiesRepository: ServerPropertiesRepository,
    private val personRepository: PersonRepository
) {

    @GetMapping("/health")
    fun healthCheck(): ResponseEntity<String> {
        logger.info("Received health check request")

        personRepository
            .findAll()
            .forEach { person ->
                logger.info("wowsa a person w internal id: ${person!!.personId} and external keycloak: ${person.providerId}")
            }

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(environment.getRequiredProperty("health-check.message"))
    }

    @GetMapping("/health/db")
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
