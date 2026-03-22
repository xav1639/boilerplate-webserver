package site.boilerplate.config

import io.github.bucket4j.BucketConfiguration
import io.github.bucket4j.distributed.ExpirationAfterWriteStrategy
import io.github.bucket4j.redis.lettuce.Bucket4jLettuce
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager
import io.lettuce.core.RedisClient
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import java.time.Duration

@Profile("!cds-training")
@Configuration
class RateLimitConfig {
    @Value($$"${rate-limiter.bucket-size}")
    var bucketSize: Long = 0L

    @Autowired
    lateinit var redisClient: RedisClient

    @Bean
    fun redisProxyManager(): LettuceBasedProxyManager<ByteArray> =
        Bucket4jLettuce
            .casBasedBuilder(redisClient)
            .expirationAfterWrite(
                ExpirationAfterWriteStrategy
                    .basedOnTimeForRefillingBucketUpToMax(refillDuration)
            ).build()

    @Bean
    fun authenticatedUsersBucketConfiguration(): BucketConfiguration =
        BucketConfiguration
            .builder()
            .addLimit { limit ->
                limit
                    .capacity(bucketSize)
                    .refillIntervally(
                        bucketSize,
                        refillDuration
                    )
            }.build()

    companion object {
        private val refillDuration = Duration.ofMinutes(1L)
    }
}
