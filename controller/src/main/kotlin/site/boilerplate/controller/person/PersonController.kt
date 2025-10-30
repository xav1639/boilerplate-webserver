package site.boilerplate.controller.person

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import site.boilerplate.controller.Routes
import site.boilerplate.entity.Person
import site.boilerplate.logging.logger
import site.boilerplate.model.JwtClaims
import site.boilerplate.repository.PersonRepository

@RestController
class PersonController(
    private val personRepository: PersonRepository
) {
    @GetMapping(Routes.Person.ALL)
    fun getAllPersons(jwtClaims: JwtClaims): ResponseEntity<List<Person>> {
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
