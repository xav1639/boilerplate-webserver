package site.boilerplate.model

import java.sql.Timestamp
import java.time.Instant
import kotlin.time.ExperimentalTime

/**
 * WARNING: If you change the OAuth2.0 Provider from Keycloak this will probably break
 */
open class JwtClaims {

    open var sub: String? = null

    open var resourceAccess: ResourceAccess? = null

    open var emailVerified: Boolean? = null

    open var allowedOrigins: List<String>? = null

    open var iss: String? = null

    open var typ: String? = null

    open var preferredUsername: String? = null

    open var givenName: String? = null

    open var sid: String? = null

    open var aud: List<String>? = null

    open var acr: Long? = null

    open var realmAccess: RealmAccess? = null

    open var azp: String? = null

    open var authTime: Timestamp? = null

    open var scope: String? = null

    open var name: String? = null

    open var exp: Instant? = null

    open var iat: Instant? = null

    open var familyName: String? = null

    open var jti: String? = null

    open var email: String? = null

    @OptIn(ExperimentalTime::class)
    override fun toString(): String {
        return """
            JwtClaims(
                sub=$sub, 
                resourceAccess={
                    account={
                        roles=${resourceAccess?.account?.roles}
                    }
                },
                emailVerified=$emailVerified,
                allowedOrigins=$allowedOrigins,
                iss=$iss,
                typ=$typ,
                preferredUsername=$preferredUsername,
                givenName=$givenName,
                sid=$sid,
                aud=$aud,
                acr=$acr,
                realmAccess={
                    roles=${realmAccess?.roles},
                },
                azp=$azp,
                authTime=$authTime,
                scope=$scope,
                name=$name,
                exp=$exp,
                iat=$iat,
                familyName=$familyName,
                jti=$jti,
                email=$email
            )
        """.trimIndent()
    }
}

class Account(
    val roles: List<String>
)

class RealmAccess(
    val roles: List<String>
)

class ResourceAccess(
    val account: Account
)
