package site.boilerplate.controller

object Routes {
    private const val API = "/api"

    const val HEALTH = "$API/health"
    const val PERSON = "$API/person"

    object Health {
        const val DB = "$HEALTH/db"
    }

    object Person {
        const val ALL = "$PERSON/all"
    }
}
