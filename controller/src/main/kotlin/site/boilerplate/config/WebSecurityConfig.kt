package site.boilerplate.config

import com.fasterxml.jackson.databind.util.Converter
import com.nimbusds.jose.JOSEObjectType
import com.nimbusds.jose.proc.DefaultJOSEObjectTypeVerifier
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.env.Environment
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import org.springframework.security.web.SecurityFilterChain
import site.boilerplate.controller.Routes

@Configuration
@EnableWebSecurity
class WebSecurityConfig {
    @Autowired
    lateinit var environment: Environment

    @Value($$"${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    lateinit var issuerUri: String

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain =
        http
            .authorizeHttpRequests {
                val baseConfig =
                    if (environment.activeProfiles.contains("dev")) {
                        it
                            .requestMatchers(
                                SWAGGER_UI_PATH,
                                SWAGGER_UI_HTML_PATH,
                                API_DOCS_PATH
                            ).permitAll()
                    } else {
                        it
                    }

                baseConfig
                    .requestMatchers("${Routes.HEALTH}/**")
                    .permitAll()
                    .anyRequest()
                    .authenticated()
            }.oauth2ResourceServer { it.jwt { } }
            .build()

    @Bean
    fun jwtDecoder(): JwtDecoder =
        NimbusJwtDecoder
            .withIssuerLocation(issuerUri)
            .jwtProcessorCustomizer {
                it.jwsTypeVerifier =
                    DefaultJOSEObjectTypeVerifier(
                        JOSEObjectType(AT_JWT)
                    )
            }.build()

    companion object {
        private const val AT_JWT = "at+jwt"

        private const val SWAGGER_UI_PATH = "/swagger-ui/**"
        private const val SWAGGER_UI_HTML_PATH = "/swagger-ui.html"
        private const val API_DOCS_PATH = "/v3/api-docs/**"
    }
}
