package dev.lkey.gallery

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import dev.lkey.gallery.ui.screens.DetailScreen
import dev.lkey.gallery.ui.screens.HomeScreen

sealed interface Screen {
    data object Home : Screen
    data class Detail(val key: String) : Screen
}

@Composable
fun GalleryNavHost() {
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }
    when (val s = screen) {
        Screen.Home -> HomeScreen(
            onOpenDetail = { key -> screen = Screen.Detail(key) }
        )
        is Screen.Detail -> DetailScreen(
            key = s.key,
            onBack = { screen = Screen.Home }
        )
    }
}

