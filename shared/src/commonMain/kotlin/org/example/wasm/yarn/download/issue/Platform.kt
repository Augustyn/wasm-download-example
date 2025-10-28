package org.example.wasm.yarn.download.issue

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform