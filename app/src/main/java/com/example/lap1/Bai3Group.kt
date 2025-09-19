package com.example.lap1

fun main() {
    // Create a list of integers
    val numbers = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    println("Original list: $numbers")

    // Convert the list into a set (removes duplicate elements)
    val setOfNumbers = numbers.toSet()
    println("Set from list (duplicates removed): $setOfNumbers")

    // Create two sets to work with
    val set1 = setOf(1, 2, 3)
    val set2 = mutableSetOf(3, 4, 5)
    println("Set 1: $set1")
    println("Set 2: $set2")

    // Find the intersection of the two sets
    val intersection = set1.intersect(set2)
    println("Intersection of set1 and set2: $intersection")

    // Find the union of the two sets
    val union = set1.union(set2)
    println("Union of set1 and set2: $union")
}
