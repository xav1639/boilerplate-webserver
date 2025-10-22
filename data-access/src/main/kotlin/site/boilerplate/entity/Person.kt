package site.boilerplate.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table
class Person (

    @Id
    @GeneratedValue
    val personId: Long = 0L,

    @Column
    val keycloakSub: String
)
