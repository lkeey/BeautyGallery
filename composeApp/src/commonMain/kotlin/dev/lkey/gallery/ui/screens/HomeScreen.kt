package dev.lkey.gallery.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.lkey.gallery.data.ActivityItem
import dev.lkey.gallery.presentation.HomeEvent
import dev.lkey.gallery.presentation.HomeViewModel
import dev.lkey.gallery.ui.components.ActivityImage
import dev.lkey.gallery.ui.components.OfflineOverlay
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenDetail: (String) -> Unit,
    vm: HomeViewModel = koinInject()
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) { vm.onEvent(HomeEvent.Load) }

    Scaffold { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding)) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = { vm.onEvent(HomeEvent.QueryChanged(it)) },
                    label = { Text("Поиск по типу (например, education)") },
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = { vm.onEvent(HomeEvent.Search(state.query.ifBlank { null })) }) { Text("Искать") }
            }
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { vm.onEvent(HomeEvent.AddRandom) }) { Text("Добавить случайную") }
            }
            if (state.isLoading) {
                Row(Modifier.padding(16.dp)) { CircularProgressIndicator() }
            }
            state.error?.let { Text("Ошибка: $it", color = MaterialTheme.colorScheme.error) }
            LazyColumn(Modifier.fillMaxSize().padding(top = 8.dp)) {
                items(state.items) { item -> ActivityRow(
                    item = item,
                    isFavorite = state.favoriteKeys.contains(item.key),
                    onToggleFavorite = { vm.onEvent(HomeEvent.ToggleFavorite(item)) },
                    onOpen = { onOpenDetail(item.key) }
                ) }
            }
        }
        OfflineOverlay(onRetry = { vm.onEvent(HomeEvent.Search(state.query.ifBlank { null })) })
        }
    }
}

@Composable
private fun ActivityRow(
    item: ActivityItem,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onOpen: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().clickable { onOpen() }.padding(12.dp)
    ) {
        ActivityImage(query = item.activity, modifier = Modifier.fillMaxWidth().height(160.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(item.activity, style = MaterialTheme.typography.titleMedium)
            IconButton(onClick = onToggleFavorite) {
                Icon(Icons.Default.Favorite, contentDescription = null, tint = if (isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text("Тип: ${item.type} · Участники: ${item.participants} · Цена: ${item.price}", style = MaterialTheme.typography.bodySmall)
    }
}

