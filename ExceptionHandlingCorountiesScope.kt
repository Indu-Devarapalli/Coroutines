package com.example.myapplication

import kotlinx.coroutines.*

//Exception Handling Properties in CoroutineScope

/* fun main() = runBlocking {
    // Define exception handler
    val handler = CoroutineExceptionHandler { _, exception ->
        println("Handled in CoroutineExceptionHandler: ${exception.message}")
    }

    val scope = CoroutineScope(Dispatchers.Default + handler)

    scope.launch {
        println("Launching coroutine...")
        throw RuntimeException("Something went wrong!")
    }

    delay(500) // Give coroutine time to complete
} */

// supervisorScope
/*

fun main() = runBlocking {
    val handler = CoroutineExceptionHandler { _, exception ->
        println("Caught by handler: ${exception.message}")
    }

    supervisorScope {
        launch(handler) {
            println("Task 1 throwing exception...")
            throw RuntimeException("Crash in Task 1")
        }

        launch {
            delay(200)
            println("Task 2 completed")
        }
    }

    println("Main finished")
}
*/

// supervisorScope using async ,await ,try-catch

import kotlinx.coroutines.*

fun main() = runBlocking {
    supervisorScope {
        val deferred1 = async {
            println("Async Task 1: will fail")
            throw IllegalStateException("Task 1 failed")
        }

        val deferred2 = async {
            delay(200)
            println("Async Task 2: success")
            "Result from Task 2"
        }

        val result = try {
            val r1 = deferred1.await()  
            val r2 = deferred2.await()
            "$r1 + $r2"
        } catch (e: Exception) {
            println("Caught in try-catch: ${e.message}")
            "Fallback result"
        }

        println("Result: $result")
    }
}
