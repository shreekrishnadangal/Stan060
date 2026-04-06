package com.example.stan060

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform