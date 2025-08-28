package dev.lkey.gallery

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import dev.lkey.gallery.di.initKoin

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "BeautyGallery",
    ) {
        App()
    }
}