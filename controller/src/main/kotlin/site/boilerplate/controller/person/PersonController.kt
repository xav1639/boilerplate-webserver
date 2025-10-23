package site.boilerplate.controller.person

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.logging.logger
import site.boilerplate.repository.PersonRepository

@Controller
@RequestMapping(Routes.PERSON)
class PersonController(
    private val personRepository: PersonRepository
) {

    @GetMapping(Routes.Person.ALL)
    fun getAllPersons(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<Person>> {
        // Access JWT claims
        val userId = jwt.subject  // Usually the user's unique ID
        val username = jwt.getClaim<String>("preferred_username") // Keycloak username
        val email = jwt.getClaim<String>("email")
        val name = jwt.getClaim<String>("name")
        
        logger.info("Received request to get all persons from user: $username (ID: $userId), email: $email, name: $name")

        val persons = personRepository.findAll()

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(persons)
    }

    companion object {
        private val logger = logger()
    }
}
