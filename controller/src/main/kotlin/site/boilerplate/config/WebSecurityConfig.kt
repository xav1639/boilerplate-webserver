package site.boilerplate.config

import com.fasterxml.jackson.databind.util.Converter
import com.nimbusds.jose.JOSEObjectType
import com.nimbusds.jose.proc.DefaultJOSEObjectTypeVerifier
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.env.Environment
import org.springframework.core.env.getRequiredProperty
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter
import org.springframework.web.cors.CorsConfiguration
import site.boilerplate.controller.Routes

@Configuration
@EnableWebSecurity
class WebSecurityConfig {
    @Autowired
    lateinit var environment: Environment

    @Value($$"${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    lateinit var issuerUri: String

    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        val isDev = environment.activeProfiles.contains("dev")

        return http
            .configureCors()
            .configureHeaders(isDev)
            .configureRoutes(isDev)
            .csrf { it.disable() } // todo - BWA-46 will implement httpOnly cookies + CSRF protection
            .oauth2ResourceServer { it.jwt { } }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .build()
    }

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

    private fun HttpSecurity.configureCors(): HttpSecurity =
        this
            .cors {
                it.configurationSource {
                    CorsConfiguration().apply {
                        allowedOrigins =
                            environment
                                .getRequiredProperty("cors.allowed-origins")
                                .split(",")
                                .map { url -> url.trim() }

                        allowedMethods =
                            listOf(
                                HttpMethod.DELETE.name(),
                                HttpMethod.GET.name(),
                                HttpMethod.OPTIONS.name(),
                                HttpMethod.PATCH.name(),
                                HttpMethod.POST.name(),
                                HttpMethod.PUT.name()
                            )

                        allowedHeaders =
                            listOf(
                                HttpHeaders.ACCEPT,
                                HttpHeaders.AUTHORIZATION,
                                HttpHeaders.CONTENT_TYPE,
                                HttpHeaders.ORIGIN
                            )

                        allowCredentials = true
                        maxAge = ONE_HOUR
                    }
                }
            }

    private fun HttpSecurity.configureHeaders(isDev: Boolean): HttpSecurity =
        this
            .headers {
                it.contentTypeOptions { } // auto sets X-Content-Type-Options: nosniff
                it.frameOptions { frameOptions -> frameOptions.deny() }
                it.xssProtection { xss -> xss.disable() }
                it.permissionsPolicyHeader { permissionsPolicy ->
                    permissionsPolicy.policy("geolocation=(), microphone=(), camera=()")
                }
                it.referrerPolicy { referrer ->
                    referrer.policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN)
                }
                it.contentSecurityPolicy { csp ->
                    csp.policyDirectives(
                        "default-src 'self'; frame-ancestors 'none'; base-uri 'self'; form-action 'self'"
                    )
                }
                it.httpStrictTransportSecurity { hsts ->
                    if (isDev) {
                        hsts.disable()
                    } else {
                        hsts.maxAgeInSeconds(MAX_AGE_SECONDS) // TODO - change to a year after deploying
                        hsts.includeSubDomains(true)
                        hsts.preload(true)
                    }
                }
            }

    private fun HttpSecurity.configureRoutes(isDev: Boolean): HttpSecurity =
        this
            .authorizeHttpRequests {
                val baseConfig =
                    if (isDev) {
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
            }

    companion object {
        private const val ONE_HOUR = 3600L
        private const val MAX_AGE_SECONDS = 300L

        private const val AT_JWT = "at+jwt"

        private const val SWAGGER_UI_PATH = "/swagger-ui/**"
        private const val SWAGGER_UI_HTML_PATH = "/swagger-ui.html"
        private const val API_DOCS_PATH = "/v3/api-docs/**"
    }
}
