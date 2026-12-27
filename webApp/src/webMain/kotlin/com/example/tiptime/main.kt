package com.example.tiptime

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.example.tiptime.ui.TipTimeLayout

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
        TipTimeLayout()
    }
}
