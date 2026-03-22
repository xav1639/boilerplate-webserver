package site.boilerplate.filter

import io.github.bucket4j.BucketConfiguration
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager
import jakarta.servlet.Filter
import jakarta.servlet.FilterChain
import jakarta.servlet.ServletRequest
import jakarta.servlet.ServletResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.context.annotation.Profile
import org.springframework.core.annotation.Order
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import site.boilerplate.logging.logger
import site.boilerplate.service.RateLimitKeyService

@Component
@Profile("!cds-training")
@Order(Filters.RATE_LIMIT)
class RateLimitFilter(
    private val bucketConfiguration: BucketConfiguration,
    private val proxyManager: LettuceBasedProxyManager<ByteArray>,
    private val rateLimitKeyService: RateLimitKeyService
) : Filter {
    // In a real application, this should probably be adjusted to accommodate actual needs
    @Suppress("TooGenericExceptionCaught")
    override fun doFilter(
        request: ServletRequest,
        response: ServletResponse,
        chain: FilterChain
    ) {
        request as HttpServletRequest
        response as HttpServletResponse

        // Authenticated routes will use the user ID as a key, otherwise the remote IP address
        val userId = rateLimitKeyService.getUserId(request)
        val bucketKey = userId ?: request.remoteAddr

        val authenticatedBucket =
            proxyManager
                .getProxy(
                    bucketKey.toByteArray()
                ) { bucketConfiguration }

        logger.debug(
            "\n" +
                """
                +=============================================+
                    Source IP: ${request.remoteAddr}
                    Target URI: ${request.servletPath}
                    
                    Available Tokens: ${authenticatedBucket.availableTokens}
                +=============================================+
                """.trimIndent()
        )

        try {
            if (authenticatedBucket.tryConsume(1)) {
                logger.debug("Request consumed, remaining balance: ${authenticatedBucket.availableTokens}")

                chain.doFilter(request, response)
            } else {
                logger.debug("Available tokens exhausted...")

                response.failed(HttpStatus.TOO_MANY_REQUESTS)
            }
        } catch (e: Exception) {
            logger.error(
                "Exception occurred while trying to consume request from " +
                    "${request.remoteAddr} to ${request.servletPath}: ",
                e
            )

            response.failed(HttpStatus.INTERNAL_SERVER_ERROR)
        }
    }

    private fun HttpServletResponse.failed(status: HttpStatus) {
        this.contentType = MediaType.TEXT_PLAIN_VALUE
        this.status = status.value()
        this.writer.append(status.reasonPhrase)
    }

    companion object {
        private val logger = logger()
    }
}
