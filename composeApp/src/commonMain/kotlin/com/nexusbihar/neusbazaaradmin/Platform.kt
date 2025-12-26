package com.nexusbihar.neusbazaaradmin

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform