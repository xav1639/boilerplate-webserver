package site.boilerplate.service

import jakarta.servlet.http.HttpServletRequest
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
        val authHeader = request.getHeader("Authorization") ?: return null

        if (!authHeader.startsWith("Bearer ")) return null

        return try {
            val token = authHeader.substring(7)
            val jwt = jwtDecoder.decode(token)

            jwt.subject
        } catch (e: Exception) {
            null
        }
    }

    fun isAuthenticated(request: HttpServletRequest): Boolean = getUserId(request) != null
}
