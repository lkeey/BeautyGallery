package dev.lkey.gallery.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
private data class MetSearchResponse(
    val total: Int = 0,
    val objectIDs: List<Int>? = null
)

@Serializable
private data class MetObject(
    @SerialName("primaryImage") val primaryImage: String? = null,
    @SerialName("primaryImageSmall") val primaryImageSmall: String? = null
)

class MetMuseumClient(private val http: HttpClient = createHttpClient()) {
    private val base = "https://collectionapi.metmuseum.org/public/collection/v1"

    suspend fun firstImageUrl(query: String): String? {
        val search: MetSearchResponse = http.get("$base/search") {
            parameter("q", query)
            parameter("hasImages", true)
        }.body()
        val id = search.objectIDs?.firstOrNull() ?: return null
        val obj: MetObject = http.get("$base/objects/$id").body()
        return obj.primaryImage?.takeIf { it.isNotBlank() } ?: obj.primaryImageSmall
    }
}

