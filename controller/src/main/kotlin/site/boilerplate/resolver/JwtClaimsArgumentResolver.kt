package site.boilerplate.resolver

import org.springframework.core.MethodParameter
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.stereotype.Component
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer
import site.boilerplate.model.Account
import site.boilerplate.model.JwtClaims
import site.boilerplate.model.RealmAccess
import site.boilerplate.model.ResourceAccess
import site.boilerplate.string.camelToSnakeCase
import java.sql.Timestamp
import kotlin.reflect.KMutableProperty1
import kotlin.reflect.KProperty1
import kotlin.reflect.full.memberProperties
import kotlin.text.replace

@Component
class JwtClaimsArgumentResolver : HandlerMethodArgumentResolver {
    override fun supportsParameter(parameter: MethodParameter): Boolean =
        parameter.parameterType == JwtClaims::class.java

    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?,
    ): JwtClaims {
        val jwtClaims = JwtClaims()

        val jwt =
            SecurityContextHolder
                .getContext()
                .authentication
                ?.principal as Jwt?

        jwt?.run {
            JwtClaims::class.memberProperties.forEach {
                var key = it.name.camelToSnakeCase()

                if (key == "allowed_origins") key = key.replace("_", "-")

                val claimsValue = jwt.claims[key]

                writeToJwtClaims(
                    claimsValue = claimsValue,
                    jwtClaims = jwtClaims,
                    property = it,
                )
            }
        }

        return jwtClaims
    }

    @Suppress("UNCHECKED_CAST")
    private fun writeToJwtClaims(
        claimsValue: Any?,
        jwtClaims: JwtClaims,
        property: KProperty1<JwtClaims, *>,
    ) {
        if (claimsValue != null && property is KMutableProperty1<*, *>) {
            val valueToWrite =
                when (property.returnType.classifier) {
                    Long::class -> (claimsValue as String).toLong()
                    Timestamp::class -> Timestamp((claimsValue as Long) * ONE_THOUSAND_MILLISECONDS)
                    RealmAccess::class -> {
                        claimsValue as Map<String, Any>

                        RealmAccess(
                            roles = claimsValue["roles"] as List<String>,
                        )
                    }
                    ResourceAccess::class -> {
                        claimsValue as Map<String, Any?>

                        val account = claimsValue["account"] as Map<String, Any?>
                        val roles = account["roles"] as List<String>

                        ResourceAccess(
                            account =
                                Account(
                                    roles = roles,
                                ),
                        )
                    }
                    else -> claimsValue
                }

            property.setter.call(jwtClaims, valueToWrite)
        }
    }

    companion object {
        private const val ONE_THOUSAND_MILLISECONDS = 1000
    }
}
