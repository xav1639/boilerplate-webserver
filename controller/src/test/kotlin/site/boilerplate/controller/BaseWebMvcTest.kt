package site.boilerplate.controller

import io.github.bucket4j.BucketConfiguration
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import site.boilerplate.service.RateLimitKeyService

abstract class BaseWebMvcTest {
    @MockitoBean
    lateinit var rateLimitKeyService: RateLimitKeyService

    @MockitoBean
    lateinit var jwtDecoder: JwtDecoder

    @MockitoBean
    lateinit var bucketConfiguration: BucketConfiguration

    @MockitoBean
    lateinit var proxyManager: LettuceBasedProxyManager<ByteArray>

    @Autowired
    lateinit var mockMvc: MockMvc
}
