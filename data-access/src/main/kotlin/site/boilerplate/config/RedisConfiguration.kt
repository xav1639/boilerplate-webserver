package site.boilerplate.config

import io.lettuce.core.RedisClient
import io.lettuce.core.RedisURI
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RedisConfiguration {
    @Value($$"${spring.datasource.redis.host}")
    lateinit var host: String

    @Value($$"${spring.datasource.redis.username}")
    lateinit var username: String

    @Value($$"${spring.datasource.redis.password}")
    lateinit var password: String

    @Value($$"${spring.datasource.redis.port}")
    var port: Int = 0

    @Bean
    fun redisClient(): RedisClient =
        RedisClient
            .create(
                RedisURI
                    .builder()
                    .withHost(host)
                    .withPort(port)
                    .withAuthentication(
                        username,
                        password.toCharArray()
                    ).build()
            )
}
