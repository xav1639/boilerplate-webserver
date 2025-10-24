package site.boilerplate.controller.person

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.logging.logger
import site.boilerplate.model.JWTClaims
import site.boilerplate.repository.PersonRepository

@Controller
class PersonController(
    private val personRepository: PersonRepository,
    private val jwtClaims: JWTClaims
) {

    @GetMapping(Routes.Person.ALL)
    fun getAllPersons(): ResponseEntity<List<Person>> {
        logger.info("Request received from ${jwtClaims.email} to fetch all persons")

        val persons = personRepository.findAll()

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(persons)
    }

    companion object {
        private val logger = logger()
    }
}
