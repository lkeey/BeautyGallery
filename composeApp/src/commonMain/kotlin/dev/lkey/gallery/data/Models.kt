package dev.lkey.gallery.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ActivityItem(
    val activity: String,
    val availability: Double,
    val type: String,
    val participants: Int,
    val price: Double,
    val accessibility: String,
    val duration: String,
    val kidFriendly: Boolean,
    val link: String?,
    @SerialName("key") val key: String
)

@Serializable
data class ActivityFilter(
    val type: String? = null
)

