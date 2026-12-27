package com.example.tiptime

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.tiptime.ui.TipTimeLayout

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "TipTime",
    ) {
        TipTimeLayout()
    }
}
