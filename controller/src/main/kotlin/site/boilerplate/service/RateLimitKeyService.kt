package site.boilerplate.service

import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpHeaders
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.stereotype.Service
import site.boilerplate.logging.logger

@Service
class RateLimitKeyService(
    private val jwtDecoder: JwtDecoder
) {
    @Suppress("TooGenericExceptionCaught")
    fun getUserId(request: HttpServletRequest): String? {
        val bearerPrefix = "Bearer "

        val authHeader =
            request
                .getHeader(HttpHeaders.AUTHORIZATION)
                ?.takeIf { it.startsWith(bearerPrefix) }
                ?: return null

        return try {
            val token = authHeader.substring(bearerPrefix.length)
            val jwt = jwtDecoder.decode(token)

            jwt.subject
        } catch (e: Exception) {
            logger.error("Exception caught trying to decode JWT token: ", e)

            null
        }
    }

    companion object {
        private val logger = logger()
    }
}
