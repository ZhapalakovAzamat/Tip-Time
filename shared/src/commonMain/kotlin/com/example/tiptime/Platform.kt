package com.example.tiptime

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
