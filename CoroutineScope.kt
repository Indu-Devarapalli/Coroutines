package com.example.myapplication

import kotlinx.coroutines.*

fun main() {
    // Create a CoroutineScope
    val scope = CoroutineScope(Dispatchers.Default)

    println("Main starts: ${Thread.currentThread().name}")

    // Launch a coroutine inside the scope
    scope.launch {
        println("Coroutine starts: ${Thread.currentThread().name}")
        delay(2000L)
        println("Coroutine ends after delay")
    }

    // Delay the main thread to allow coroutine to finish
    Thread.sleep(3000L)

    println("Main ends")
}
