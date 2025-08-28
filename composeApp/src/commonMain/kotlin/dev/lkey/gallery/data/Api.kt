package dev.lkey.gallery.data

import dev.lkey.gallery.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

internal fun createHttpClient(engine: HttpClient? = null): HttpClient {
    val base = engine ?: HttpClient()
    return base.config {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
                encodeDefaults = true
            })
        }
        install(Logging) {
            level = LogLevel.INFO
        }
    }
}

class BoredApi(private val client: HttpClient = createHttpClient()) {
    private val host = BuildConfig.baseUrl

    suspend fun getRandom(): ActivityItem {
        return client.get("$host/random").body()
    }

    suspend fun getByKey(key: String): ActivityItem {
        return client.get("$host/activity/$key").body()
    }

    suspend fun filter(type: String? = null): List<ActivityItem> {
        return client.get("$host/filter") {
            if (!type.isNullOrBlank()) parameter("type", type)
        }.body()
    }
}

