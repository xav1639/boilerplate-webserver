package site.boilerplate.filter

// Assign int to specify order that filter should run, use in @Order annotation
interface Filters {
    companion object {
        const val RATE_LIMIT = 1
    }
}
