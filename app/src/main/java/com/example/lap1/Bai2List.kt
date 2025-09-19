package com.example.lap1

fun main() {
    // Immutable list of numbers
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Numbers: $numbers")

    // Size of the list
    println("The list has ${numbers.size} elements.")

    // Access element by index
    println("The first element is: ${numbers[0]}")

    // Reverse another list
    val colors = listOf("red", "blue", "green")
    println("Original colors: $colors")
    println("Reversed colors: ${colors.reversed()}")

    // Mutable list of entrees
    val entrees = mutableListOf<String>()
    println("Empty entree list: $entrees")

    // Add an item
    entrees.add("spaghetti")
    println("After adding: $entrees")

    // Update the first item
    entrees[0] = "lasagna"
    println("After updating: $entrees")

    // Remove an item
    entrees.remove("lasagna")
    println("After removing: $entrees")
}
