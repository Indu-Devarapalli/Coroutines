package com.example.myapplication

import kotlinx.coroutines.*

//Example 1: Using try-catch inside coroutine

/*fun main() = runBlocking {
    val job = launch {
        try {
            println("Starting task...")
            delay(1000)
            throw RuntimeException("Something went wrong!")
        } catch (e: Exception) {
            println("Caught exception: ${e.message}")
        }
    }
    job.join()
    println("Job done")
}
 */

//Example 2: Exception in async

 /* fun main() = runBlocking {
    val deferred = async {
        println("Starting async task...")
        delay(100)
        throw Exception("Something failed in async!")
    }

    try {
        deferred.await()
    } catch (e: Exception) {
        println("Caught exception from async: ${e.message}")
    }

    println("Main continues.")
}
  */

//Example 3: Using CoroutineExceptionHandler

fun main() = runBlocking {
    val handler = CoroutineExceptionHandler { _, exception ->
        println("Caught exception in handler: ${exception.message}")
    }

    val job = launch(handler) {
        println("Inside coroutine with handler")
        throw RuntimeException("Crash in coroutine!")
    }

    job.join()
}