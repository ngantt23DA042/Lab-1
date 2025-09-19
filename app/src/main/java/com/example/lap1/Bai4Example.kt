package com.example.lap1

// Define a singleton object
object DataProviderManager {
    fun provideData(): String {
        return "Here is your data!"
    }
}

// Define an enum class
enum class Direction {
    NORTH, SOUTH, WEST, EAST
}

fun main() {
    // Call the singleton object
    println(DataProviderManager.provideData())

    // Example of try-catch
    try {
        val number = "abc".toInt() // will throw an exception
        println("Number is $number")
    } catch (exception: Exception) {
        println("Error: ${exception.message}")
    }

    // Using enum with when expression
    val direction = Direction.NORTH
    when (direction) {
        Direction.NORTH -> {
            println("You are heading North")
        }
        Direction.SOUTH -> {
            println("You are heading South")
        }
        Direction.WEST -> {
            println("You are heading West")
        }
        Direction.EAST -> {
            println("You are heading East")
        }
    }
}
