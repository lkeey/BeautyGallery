package dev.lkey.gallery

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import dev.lkey.gallery.ui.screens.DetailScreen
import dev.lkey.gallery.ui.screens.HomeScreen
import dev.lkey.gallery.ui.screens.FavoritesScreen

sealed interface Screen {
    sealed interface Root : Screen {
        data object Home : Root
        data object Favorites : Root
    }
    data class HomeRoot(val tab: Root = Root.Home) : Screen
    data class Detail(val key: String) : Screen
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryNavHost() {
    var screen by remember { mutableStateOf<Screen>(Screen.HomeRoot()) }
    when (val s = screen) {
        is Screen.HomeRoot -> Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = s.tab == Screen.Root.Home,
                        onClick = { screen = Screen.HomeRoot(Screen.Root.Home) },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Главная") }
                    )
                    NavigationBarItem(
                        selected = s.tab == Screen.Root.Favorites,
                        onClick = { screen = Screen.HomeRoot(Screen.Root.Favorites) },
                        icon = { Icon(Icons.Default.Favorite, null) },
                        label = { Text("Избранное") }
                    )
                }
            }
        ) { inner ->
            when (s.tab) {
                Screen.Root.Home -> HomeScreen(
                    onOpenDetail = { key -> screen = Screen.Detail(key) }
                )
                Screen.Root.Favorites -> FavoritesScreen(
                    onOpenDetail = { key -> screen = Screen.Detail(key) }
                )
            }
        }
        is Screen.Detail -> DetailScreen(
            key = s.key,
            onBack = { screen = Screen.HomeRoot() }
        )
    }
}

