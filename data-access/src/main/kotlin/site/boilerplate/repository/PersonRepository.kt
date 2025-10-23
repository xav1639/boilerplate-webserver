package site.boilerplate.repository

import org.springframework.data.jpa.repository.JpaRepository
import site.boilerplate.entity.Person

interface PersonRepository : JpaRepository<Person?, Long?>
