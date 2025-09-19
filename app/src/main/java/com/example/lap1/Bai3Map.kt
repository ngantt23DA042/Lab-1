package com.example.lap1

fun main() {
    // Create a map that stores people's names and ages
    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23
    )
    println("Initial list: $peopleAges")

    // Add a new entry using put()
    peopleAges.put("Barbara", 42)
    println("After adding Barbara: $peopleAges")

    // Add a new entry using the [] operator
    peopleAges["Joe"] = 51
    println("After adding Joe: $peopleAges")

    // Print each person with their age
    for ((name, age) in peopleAges) {
        println("$name is $age years old.")
    }
}
