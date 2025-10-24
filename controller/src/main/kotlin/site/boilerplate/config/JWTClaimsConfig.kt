package site.boilerplate.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.ScopedProxyMode
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.context.annotation.RequestScope
import site.boilerplate.model.Account
import site.boilerplate.model.JWTClaims
import site.boilerplate.model.RealmAccess
import site.boilerplate.model.ResourceAccess
import site.boilerplate.string.camelToSnakeCase
import java.sql.Timestamp
import kotlin.reflect.KMutableProperty1
import kotlin.reflect.full.memberProperties

/**
 * WARNING: If you change the OAuth2.0 Provider from Keycloak this will probably break
 *
 * If you add complex types to Keycloak responses, this will probably also break. Add
 * a new class type to the `when` block if you do.
 */
@Configuration
class JWTClaimsConfig {

    @Bean
    @RequestScope(proxyMode = ScopedProxyMode.TARGET_CLASS)
    @Suppress("unchecked_cast")
    fun jwtClaims(): JWTClaims {
        val jwt = SecurityContextHolder
            .getContext()
            .authentication
            ?.principal as Jwt?

        val jwtClaims = JWTClaims()

        jwt?.run {
            jwtClaims.apply {
                JWTClaims::class.memberProperties.forEach {
                    var key = it.name.camelToSnakeCase()

                    if (key == "allowed_origins") {
                        key = key.replace("_", "-")
                    }

                    val claimsValue = jwt.claims[key]

                    if (claimsValue != null && it is KMutableProperty1) {
                        when (it.returnType.classifier) {
                            Long::class -> it.setter.call(this, (claimsValue as String).toLong())
                            Timestamp::class -> it.setter.call(this, Timestamp((claimsValue as Long) * 1000))
                            RealmAccess::class -> {
                                claimsValue as Map<String, Any>

                                val realmAccess = RealmAccess(
                                    roles = claimsValue["roles"] as List<String>
                                )

                                it.setter.call(this, realmAccess)
                            }
                            ResourceAccess::class -> {
                                claimsValue as Map<String, Any?>

                                val account = claimsValue["account"] as Map<String, Any?>
                                val roles = account["roles"] as List<String>

                                val resourceAccess = ResourceAccess(
                                    account = Account(
                                        roles = roles
                                    )
                                )

                                it.setter.call(this, resourceAccess)
                            }
                            else -> it.setter.call(this, claimsValue)
                        }
                    }
                }
            }
        }

        return jwtClaims
    }
}
