package kz.kbtu.mobiledev.app.view

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun LoadingScreen() {
    Text(text = "Content is loading...")
}

@Composable
fun ErrorScreen() {
    Text(text = "An error has taken place during request proceeding")
}