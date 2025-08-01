package com.example.myapplication

import kotlinx.coroutines.*

suspend fun doWorld() = coroutineScope {  // this: CoroutineScope
    launch {
        delay(1000L)
        println("World!")
    }
    println("Hello")
}

fun main() {
    println("Before runBlocking")

    runBlocking {
        doWorld()
        println("Inside runBlocking - Start")
        delay(2000) // suspending function
        println("Inside runBlocking - End")
    }

    println("After runBlocking")
}
