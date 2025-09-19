package com.example.lap1
fun main() {
    println("Hello, world!")
    println("This is the text to print!")

    // Assign once, cannot change.
    val age = "5"
    val name = "Rover"

    // Assign and change as needed.
    var roll = 6
    var rolledValue: Int = 4

    println("You are already ${age}!")
    println("You are already ${age} days old, ${name}!")

    // Call the function.
    printHello()

    printBorder("*", 10)
    printBorder("=", 5)

    println("Result of rolling the dice: ${roll()}")

    printBorder()

    val age1 = 5
    val layers = 3

    printCakeBottom(age1, layers)

    val num = 4
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }

    val rollResult = (1..6).random()
    val luckyNumber = 4

    println("You rolled: $rollResult")

    when (rollResult) {
        luckyNumber -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }

    val dice = Dice()
    dice.roll()

    val sixSidedDice = Dice1(6)
    val twentySidedDice = Dice1(20)

    println("Six Side: ${sixSidedDice.roll()}")
    println("Twenty Side: ${twentySidedDice.roll()}")

    val myFirstDice = Dice2(6)
    val rollResult1 = myFirstDice.roll()
    println("You have sown: $rollResult1")

}

// Define the function.
fun printHello () {
    println ("Hello Kotlin")
}
fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}

fun roll(): Int {
    val randomNumber = (1..6).random()
    return randomNumber
}

fun printBorder() {
    repeat(23) {
        print("=")
    }
    println()
}

fun printCakeBottom(age1: Int, layers: Int) {
    repeat(layers) {
        repeat(age1 + 2) {
            print("@")
        }
        println()
    }
}

class Dice {
    var sides = 6

    fun roll() {
        val randomNumber = (1..6).random()
        println(randomNumber)
    }
}

class Dice1 (val numSides: Int) {

    fun roll(): Int {
        val randomNumber = (1..numSides).random()
        return randomNumber
    }
}

class Dice2(val numSides: Int) {
    fun roll(): Int {
        return (1..numSides).random()
    }
}


