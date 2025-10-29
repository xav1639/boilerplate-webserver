package site.boilerplate.string

val camelRegex = "(?<=[a-zA-Z])[A-Z]".toRegex()

fun String.camelToSnakeCase(): String =
    camelRegex
        .replace(this) {
            "_${it.value}"
        }.lowercase()
