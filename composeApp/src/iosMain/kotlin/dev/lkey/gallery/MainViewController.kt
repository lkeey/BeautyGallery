package dev.lkey.gallery

import androidx.compose.ui.window.ComposeUIViewController
import dev.lkey.gallery.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}