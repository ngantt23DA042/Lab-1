package com.example.lap1

import kotlinx.coroutines.*

// A suspend function that simulates long-running work
suspend fun getValue(): Double {
    delay(1000) // simulate a delay
    return 42.0
}

// Another suspend function that calls getValue()
suspend fun processValue() {
    val value = getValue()
    println("Processed value: ${value * 2}")
}

fun main() {
    // Launch a coroutine in GlobalScope
    GlobalScope.launch {
        val output = getValue()
        println("GlobalScope output: $output")
    }

    // Launch with a Job so we can cancel it
    val job: Job = GlobalScope.launch {
        val output = getValue()
        println("Job output: $output")
    }

    // Cancel the job before it completes
    job.cancel()
    println("Job cancelled")

    // Run in a blocking coroutine (waits until finished)
    runBlocking {
        val output = getValue()
        println("RunBlocking output: $output")
    }

    // Example with async/await
    runBlocking {
        val output = async { getValue() }  // use async instead of await{}
        println("Async output: ${output.await()}")
    }

    // Keep JVM alive long enough to see GlobalScope coroutines run
    Thread.sleep(2000)
}
