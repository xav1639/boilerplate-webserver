package site.boilerplate.logging

import org.slf4j.Logger
import org.slf4j.LoggerFactory

fun Any.logger(): Logger =
    if (this::class.isCompanion) {
        LoggerFactory.getLogger(this::class.java.enclosingClass)
    } else {
        LoggerFactory.getLogger(this::class.java)
    }
