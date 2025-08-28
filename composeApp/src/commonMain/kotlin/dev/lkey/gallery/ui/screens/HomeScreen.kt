package dev.lkey.gallery.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.lkey.gallery.data.ActivityItem
import dev.lkey.gallery.data.ActivityRepository
import kotlinx.coroutines.CancellationException

@Composable
fun HomeScreen(
    onOpenDetail: (String) -> Unit,
    repo: ActivityRepository = remember { ActivityRepository() }
) {
    val items by repo.items.collectAsState()
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        loading = true
        error = null
        try {
            repo.loadAll()
        } catch (t: Throwable) {
            if (t is CancellationException) throw t
            error = t.message
        } finally {
            loading = false
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Поиск по типу (например, education)") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = {
                loading = true
                error = null
                // Using type filter endpoint
                kotlinx.coroutines.GlobalScope.launch {
                    try {
                        repo.loadAll(type = query.ifBlank { null })
                    } catch (t: Throwable) {
                        if (t is CancellationException) throw t
                        error = t.message
                    } finally {
                        loading = false
                    }
                }
            }) { Text("Искать") }
        }

        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                kotlinx.coroutines.GlobalScope.launch {
                    try { repo.refreshRandom() } catch (_: Throwable) {}
                }
            }) { Text("Добавить случайную") }
        }

        if (loading) {
            Row(Modifier.padding(16.dp)) { CircularProgressIndicator() }
        }
        if (error != null) {
            Text("Ошибка: ${error}", color = MaterialTheme.colorScheme.error)
        }

        LazyColumn(Modifier.fillMaxSize().padding(top = 8.dp)) {
            items(items) { item ->
                ActivityRow(item) { onOpenDetail(item.key) }
            }
        }
    }
}

@Composable
private fun ActivityRow(item: ActivityItem, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().clickable { onClick() }.padding(12.dp)
    ) {
        Text(item.activity, style = MaterialTheme.typography.titleMedium)
        Text("Тип: ${item.type} · Участники: ${item.participants} · Цена: ${item.price}", style = MaterialTheme.typography.bodySmall)
    }
}

