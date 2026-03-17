package site.boilerplate.config

import com.nimbusds.jose.JOSEObjectType
import com.nimbusds.jose.proc.DefaultJOSEObjectTypeVerifier
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import org.springframework.security.oauth2.core.OAuth2TokenValidator
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.oauth2.jwt.JwtClaimValidator
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtValidators
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import kotlin.collections.set

@Configuration
class JwtConfig {
    @Value($$"${spring.security.oauth2.resourceserver.jwt.audience}")
    lateinit var audience: String

    @Value($$"${spring.security.oauth2.resourceserver.jwt.client-id}")
    lateinit var clientId: String

    @Value($$"${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    lateinit var issuerUri: String

    @Bean
    fun jwtTypeValidator(): OAuth2TokenValidator<Jwt> =
        JwtValidators
            .createAtJwtValidator()
            .audience(audience)
            .issuer(issuerUri)
            .validators { validators ->
                // Keycloak uses `azp` instead of RFC 9068's `client_id` claim
                validators["client_id"] = JwtClaimValidator("azp") { azp: String? -> azp == clientId }
            }.build()

    @Bean
    @Profile("!cds-training")
    fun jwtDecoder(jwtTypeValidator: OAuth2TokenValidator<Jwt>): JwtDecoder {
        val decoder =
            NimbusJwtDecoder
                .withIssuerLocation(issuerUri)
                .jwtProcessorCustomizer {
                    it.jwsTypeVerifier =
                        DefaultJOSEObjectTypeVerifier(
                            JOSEObjectType(AT_JWT)
                        )
                }.build()

        decoder.setJwtValidator(jwtTypeValidator)

        return decoder
    }

    companion object {
        private const val AT_JWT = "at+jwt"
    }
}
