package dev.lkey.gallery.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.lkey.gallery.data.ActivityItem
import dev.lkey.gallery.data.ActivityRepository

@Composable
fun DetailScreen(key: String, onBack: () -> Unit, repo: ActivityRepository = remember { ActivityRepository() }) {
    var item by remember { mutableStateOf<ActivityItem?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(key) {
        try {
            item = repo.getDetail(key)
        } catch (t: Throwable) {
            error = t.message
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onBack) { Text("Назад") }
        Spacer(Modifier.height(12.dp))
        when {
            error != null -> Text("Ошибка: ${error}", color = MaterialTheme.colorScheme.error)
            item == null -> Text("Загрузка...")
            else -> ActivityDetailContent(item!!)
        }
    }
}

@Composable
private fun ActivityDetailContent(item: ActivityItem) {
    Column {
        Text(item.activity, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text("Тип: ${item.type}")
        Text("Доступность: ${item.availability}")
        Text("Участники: ${item.participants}")
        Text("Сложность: ${item.accessibility}")
        Text("Длительность: ${item.duration}")
        Text("Детям подходит: ${if (item.kidFriendly) "да" else "нет"}")
        Text("Цена: ${item.price}")
        if (!item.link.isNullOrBlank()) {
            Text("Ссылка: ${item.link}", color = MaterialTheme.colorScheme.primary)
        }
        Text("Ключ: ${item.key}")
    }
}

