package dev.lkey.gallery.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ActivityRepository(private val api: BoredApi = BoredApi()) {
    private val _items = MutableStateFlow<List<ActivityItem>>(emptyList())
    val items: StateFlow<List<ActivityItem>> = _items.asStateFlow()

    suspend fun loadAll(type: String? = null) {
        val data = if (!type.isNullOrBlank()) api.filter(type) else api.filter()
        _items.value = data
    }

    suspend fun refreshRandom() {
        val random = api.getRandom()
        _items.update { listOf(random) + it }
    }

    suspend fun getDetail(key: String): ActivityItem = api.getByKey(key)
}

