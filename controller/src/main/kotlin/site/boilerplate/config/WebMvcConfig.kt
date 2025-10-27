package site.boilerplate.config

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Configuration
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import site.boilerplate.resolver.JwtClaimsArgumentResolver

@Configuration
class WebMvcConfig : WebMvcConfigurer {

    @Autowired
    lateinit var jwtClaimsArgumentResolver: JwtClaimsArgumentResolver

    override fun addArgumentResolvers(
        resolvers: MutableList<HandlerMethodArgumentResolver?>
    ) {
        resolvers.add(jwtClaimsArgumentResolver)
        super.addArgumentResolvers(resolvers)
    }
}
