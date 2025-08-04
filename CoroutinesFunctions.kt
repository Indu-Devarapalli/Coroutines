package com.example.myapplication

import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        try {
            withTimeout(2500) {  //Timeout
                repeat(5) { i ->
                    if (!isActive) { //Active function
                        println("Job is not active. Exiting...")
                        return@withTimeout
                    }
                    println("Doing task $i")
                    delay(700) // Simulate long-running task
                }
            }
        } catch (e: TimeoutCancellationException) {
            println("Job timed out!")
        }
    }

    delay(2000) // Let the coroutine work for a bit
    println("Main: Cancelling job manually.")
    job.cancel()  //cancelfunction

    job.join() // Wait until coroutine is done
    println("Main: Job has finished.")
}
