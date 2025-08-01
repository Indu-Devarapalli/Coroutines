package com.example.myapplication

import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Main starts on: ${Thread.currentThread().name}")

    val job = launch {
        // Simulate I/O-bound operation
        val fileData = withContext(Dispatchers.IO) {
            println("Reading file on: ${Thread.currentThread().name}")
            delay(1000) // Simulate delay
            "File contents here"
        }

        // Simulate CPU-bound work
        val processedData = withContext(Dispatchers.Default) {
            println("Processing data on: ${Thread.currentThread().name}")
            fileData.uppercase()
        }

        // Simulate logging, which doesn't care about the thread
        withContext(Dispatchers.Unconfined) {
            println("Logging result on: ${Thread.currentThread().name}")
            println("Processed data: $processedData")
        }
    }

    job.join()
    println("Main ends on: ${Thread.currentThread().name}")
}
