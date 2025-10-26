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
import kotlin.reflect.full.memberProperties
import kotlin.text.replace

@Component
class JwtClaimsArgumentResolver : HandlerMethodArgumentResolver {

    override fun supportsParameter(
        parameter: MethodParameter
    ): Boolean = parameter.parameterType == JwtClaims::class.java

    @Suppress("UNCHECKED_CAST")
    override fun resolveArgument(
        parameter: MethodParameter,
        mavContainer: ModelAndViewContainer?,
        webRequest: NativeWebRequest,
        binderFactory: WebDataBinderFactory?
    ): JwtClaims {
        val jwt = SecurityContextHolder
            .getContext()
            .authentication
            ?.principal as Jwt?

        val jwtClaims = JwtClaims()

        jwt?.run {
            jwtClaims.apply {
                JwtClaims::class.memberProperties.forEach {
                    var key = it.name.camelToSnakeCase()

                    if (key == "allowed_origins") key = key.replace("_", "-")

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
