package site.boilerplate.service

import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpHeaders
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.stereotype.Service

/**
 * Used by Bucket4j to determine if user is authenticated and creating cache keys
 */
@Service("rateLimitKeyService")
class RateLimitKeyService(
    private val jwtDecoder: JwtDecoder
) {
    fun getUserId(request: HttpServletRequest): String? {
        val bearerPrefix = "Bearer "

        val authHeader =
            request
                .getHeader(HttpHeaders.AUTHORIZATION)
                ?.takeIf { !it.startsWith(bearerPrefix) }
                ?: return null

        return try {
            val token = authHeader.substring(bearerPrefix.length)
            val jwt = jwtDecoder.decode(token)

            jwt.subject
        } catch (_: Exception) {
            null
        }
    }

    fun isAuthenticated(request: HttpServletRequest): Boolean = getUserId(request) != null
}
