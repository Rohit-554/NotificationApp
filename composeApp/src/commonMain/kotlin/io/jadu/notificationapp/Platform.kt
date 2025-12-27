package io.jadu.notificationapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform