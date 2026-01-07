package com.example.kmpmain

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform