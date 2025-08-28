package dev.lkey.gallery.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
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
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.type
import dev.lkey.gallery.data.ActivityItem
import dev.lkey.gallery.presentation.DetailEvent
import dev.lkey.gallery.presentation.DetailViewModel
import org.koin.compose.koinInject
import dev.lkey.gallery.ui.components.ActivityImage
import dev.lkey.gallery.ui.util.BackHandler

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(key: String, onBack: () -> Unit, vm: DetailViewModel = koinInject()) {
    val state by vm.state.collectAsState()
    LaunchedEffect(key) { vm.onEvent(DetailEvent.Load(key)) }

    Scaffold { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {
            BackHandler { onBack() }
            Row { Button(onClick = onBack) { Text("Назад") } }
            Spacer(Modifier.height(12.dp))
            when {
                state.error != null -> Text("Ошибка: ${state.error}", color = MaterialTheme.colorScheme.error)
                state.item == null -> CircularProgressIndicator()
                else -> {
                    ActivityImage(
                        query = state.item!!.activity,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    )
                    Spacer(Modifier.height(12.dp))
                    ActivityDetailContent(state.item!!)
                }
            }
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

