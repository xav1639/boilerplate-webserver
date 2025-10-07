package site.boilerplate.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.io.Serializable

@Entity
@Table
class ServerProperties(

    @Id
    @GeneratedValue
    val serverPropertiesId: Long = 0L,

    @Column
    val healthCheckResponseMessage: String
) : Serializable
