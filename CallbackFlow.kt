package com.example.myapplication

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*

fun simpleCallbackFlow(): Flow<String> = callbackFlow {
    // Simulate a simple repeating callback
    val job = CoroutineScope(Dispatchers.Default).launch {
        repeat(5) { count ->
            delay(1000)
            trySend("Tick: $count") // Send data to the flow
        }
        close() // Close the flow after sending 3 values
    }

    awaitClose {
        println("Flow closed")
        job.cancel()
    }
}

fun main() = runBlocking {
    simpleCallbackFlow().collect { value ->
        println("Collected: $value")
    }
}
