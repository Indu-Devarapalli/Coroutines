package com.example.myapplication
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

//Cold Flow

/* fun main () {
    val coldFlow = flow {
        println("Flow started")
        emit("Hello")
        emit("World")
    }

    runBlocking {
        coldFlow.collect { println("Collector 1: $it") }
        coldFlow.collect { println("Collector 2: $it") }
    }

}
*/

//StateFlow

/* fun main() = runBlocking {
    val _stateFlow = MutableStateFlow("Initial")
    val stateFlow: StateFlow<String> = _stateFlow

    // Launch a coroutine to collect from stateFlow
    launch {
        stateFlow.collect { value ->
            println("Collector: $value")
        }
    }

    delay(100)  // Small delay to let collector start
    _stateFlow.value = "Updated"

    delay(100)  // Wait to see the update before the program exits

    // SharedFlow

    val _sharedFlow = MutableSharedFlow<String>()
    val sharedFlow = _sharedFlow

    runBlocking {
        launch {
            sharedFlow.collect { println("Collector: $it") }
        }

        delay(100)
        _sharedFlow.emit("Event 1")
        _sharedFlow.emit("Event 2")
    }

}

 */

//stateIn and shareIn Operators

    fun main() = runBlocking {
        // Define a cold flow
        val coldFlow = flow {
            emit("Loading")
            delay(500)
            emit("Done")
        }

        // Convert to StateFlow
        val stateFlow = coldFlow.stateIn(
            scope = this,
            started = SharingStarted.Eagerly,
            initialValue = "Initial"
        )

        // Launch a coroutine to collect StateFlow
        launch {
            stateFlow.collect {
                println("StateFlow: $it")
            }
        }

        // Define another cold flow
        val eventFlow = flow {
            emit("Ping")
            delay(1000)
            emit("Pong")
        }

        // Convert to SharedFlow
        val sharedFlow = eventFlow.shareIn(
            scope = this,
            started = SharingStarted.Eagerly,
            replay = 0
        )

        // Launch a coroutine to collect SharedFlow
        launch {
            sharedFlow.collect {
                println("SharedFlow: $it")
            }
        }

        // Keep the main function alive long enough
        delay(2000)
    }
