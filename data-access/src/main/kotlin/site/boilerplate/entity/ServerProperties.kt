package site.boilerplate.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table
import kotlinx.serialization.Serializable

@Entity
@Serializable
@Table
class ServerProperties(
    @Id
    @GeneratedValue
    val serverPropertiesId: Long = 0L,
    @Column
    val healthCheckResponseMessage: String,
)
