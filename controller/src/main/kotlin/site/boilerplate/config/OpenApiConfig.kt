package site.boilerplate.config

import org.springdoc.core.customizers.OperationCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import site.boilerplate.model.JwtClaims

@Profile("dev")
@Configuration
class OpenApiConfig {
    @Bean
    fun jwtClaimsParameterCustomizer(): OperationCustomizer =
        OperationCustomizer { operation, handlerMethod ->
            handlerMethod
                .methodParameters
                .filter { it.parameterType == JwtClaims::class.java }
                .forEach { _ ->
                    operation
                        .parameters
                        ?.removeIf { param ->
                            param.name == "jwtClaims"
                        }
                }

            operation
        }
}
