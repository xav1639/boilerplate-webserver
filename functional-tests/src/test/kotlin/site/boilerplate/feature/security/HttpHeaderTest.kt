package site.boilerplate.feature.security

import io.restassured.module.kotlin.extensions.Given
import io.restassured.module.kotlin.extensions.Then
import io.restassured.module.kotlin.extensions.When
import org.junit.jupiter.api.Test
import org.testcontainers.shaded.com.google.common.net.HttpHeaders
import site.boilerplate.controller.Routes
import site.boilerplate.feature.FunctionalTest

class HttpHeaderTest : FunctionalTest() {
    @Test
    fun `Security headers are present in HTTP responses`() {
        When {
            get(Routes.HEALTH)
        } Then {
            statusCode(200)

            header(HttpHeaders.X_CONTENT_TYPE_OPTIONS, "nosniff")
            header(HttpHeaders.X_FRAME_OPTIONS, "DENY")
            header(HttpHeaders.PERMISSIONS_POLICY, "geolocation=(), microphone=(), camera=()")
            header(HttpHeaders.REFERRER_POLICY, "strict-origin-when-cross-origin")
            header(HttpHeaders.X_XSS_PROTECTION, null as String?)
            header(
                HttpHeaders.CONTENT_SECURITY_POLICY,
                "default-src 'self'; frame-ancestors 'none'; base-uri 'self'; form-action 'self'"
            )
        }
    }

    @Test
    fun `CORS headers are present when Origin header is sent`() {
        Given {
            header(HttpHeaders.ORIGIN, "http://localhost:5173")
        } When {
            get(Routes.HEALTH)
        } Then {
            statusCode(200)

            header(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "http://localhost:5173")
            header(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, "true")
        }
    }

    @Test
    fun `CORS preflight request returns correct headers`() {
        Given {
            header(HttpHeaders.ORIGIN, "http://localhost:5173")
            header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST")
            header(HttpHeaders.ACCESS_CONTROL_REQUEST_HEADERS, "Authorization, Content-Type")
        } When {
            options(Routes.HEALTH)
        } Then {
            statusCode(200)

            header(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "http://localhost:5173")
            header(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, "true")
            header(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, "DELETE,GET,OPTIONS,PATCH,POST,PUT")
            header(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, "Authorization, Content-Type")
            header(HttpHeaders.ACCESS_CONTROL_MAX_AGE, "3600")
        }
    }

    @Test
    fun `CORS headers are rejected for disallowed origins`() {
        Given {
            header(HttpHeaders.ORIGIN, "https://myfakesite.com")
        } When {
            get(Routes.HEALTH)
        } Then {
            statusCode(403)
        }
    }
}
