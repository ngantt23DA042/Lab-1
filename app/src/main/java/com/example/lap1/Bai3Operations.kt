package com.example.lap1

fun main() {
    // Create a map of names and ages
    val peopleAges = mutableMapOf(
        "Fred" to 31,
        "Ann" to 23,
        "Barbara" to 42,
        "Joe" to 51
    )

    // Iterate over the map and print each entry
    peopleAges.forEach { print("${it.key} is ${it.value}, ") }
    println() // line break

    // Use map + joinToString for cleaner output
    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", "))

    // Filter names with length less than 4
    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println("Filtered names (length < 4): $filteredNames")

    // A list of words
    val words = listOf("about", "acute", "balloon", "best", "brief", "class")

    // Filter words starting with "b" or "B", shuffle, take 2, then sort
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .shuffled()   // randomize order
        .take(2)      // take the first 2
        .sorted()     // sort alphabetically

    println("Filtered words: $filteredWords")
}
