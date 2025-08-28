package dev.lkey.gallery

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        dev.lkey.gallery.ui.components.AnimatedGradientBackground {
            GalleryNavHost()
        }
    }
}