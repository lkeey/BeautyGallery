package dev.lkey.gallery

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

object BuildConfig {
    const val baseUrl: String = "https://bored-api.appbrewery.com"
}