package com.example.lap1

fun main() {
    val myList = listOf("apple", "banana", "cherry")

    // Method 1: for loop with index
    println("Iterating with for loop (with index):")
    for ((index, element) in myList.withIndex()) {
        println("Element at index $index is $element")
    }

    // Method 2: while loop with index
    println("\nIterating with while loop (with index):")
    var index = 0
    while (index < myList.size) {
        println("Element at index $index is ${myList[index]}")
        index++
    }
}
