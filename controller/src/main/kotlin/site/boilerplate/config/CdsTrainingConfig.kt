package site.boilerplate.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.context.annotation.Profile
import org.springframework.security.oauth2.jwt.JwtDecoder

/**
 * This config class is used during CDS training runs in the main Dockerfile
 * to prevent some things from being autoconfigured that we don't need to
 * have during training
 */
@Profile("cds-training")
@Configuration
class CdsTrainingConfig {
    @Bean
    @Primary
    fun jwtDecoder(): JwtDecoder =
        JwtDecoder {
            throw UnsupportedOperationException("This should only be used for CDS training.")
        }
}
