package com.example.affirmations.model

import kotlin.math.PI

// Example class
class SquareCabin(val capacity: Int, val buildingMaterial: String) {
    fun hasRoom(): Boolean = capacity > 0
}

// Example function with vararg
fun addToppings(vararg toppings: String) {
    println("Toppings: ${toppings.joinToString()}")
}

fun main() {
    // 1. Compound assignment operators
    var a = 10
    val b = 5
    println("Initial a: $a, b: $b")

    a += b
    println("After += : $a")

    a -= b
    println("After -= : $a")

    a *= b
    println("After *= : $a")

    a /= b
    println("After /= : $a")

    // 2. Scope function with
    val squareCabin = SquareCabin(4, "Wood")
    with(squareCabin) {
        println("Capacity: $capacity")
        println("Material: $buildingMaterial")
        println("Has room? ${hasRoom()}")
    }

    // 3. Using math constants
    val radius = 3.0
    val area = PI * radius * radius
    println("Circle area with radius $radius = $area")

    // 4. Working with a string (simulate user input)
    val stringInTextField = "25"  // normally from: binding.costOfService.text.toString()
    println("User entered: $stringInTextField")

    // 5. Using vararg function
    addToppings("Cheese", "Tomato", "Olives")
}
