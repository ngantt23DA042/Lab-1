package com.example.lap1

// ------------------ Abstract base class ------------------
abstract class Dwelling(val residents: Int) {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double

    fun description(): String {
        return "This dwelling is made of $buildingMaterial, floor area: ${floorArea()}, residents: $residents"
    }
}

// ------------------ Subclasses ------------------

// Square house made of brick
class House(residents: Int, val length: Double) : Dwelling(residents) {
    override val buildingMaterial = "Brick"

    override fun floorArea(): Double {
        return length * length
    }
}

// Hut made of bamboo
class Hut(residents: Int, val length: Double) : Dwelling(residents) {
    override val buildingMaterial = "Bamboo"

    override fun floorArea(): Double {
        return length * length
    }
}

// Square cabin made of wood
class SquareCabin(residents: Int, val length: Double) : Dwelling(residents) {
    override val buildingMaterial = "Wood"

    override fun floorArea(): Double {
        return length * length
    }
}

// Round hut made of straw
open class RoundHut(residents: Int, val radius: Double) : Dwelling(residents) {
    override val buildingMaterial = "Straw"

    override fun floorArea(): Double {
        return Math.PI * radius * radius
    }
}

// Round tower (multi-floor) made of stone
class RoundTower(residents: Int, radius: Double, val floors: Int) : RoundHut(residents, radius) {
    override val buildingMaterial = "Stone"

    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}

// ------------------ Main function ------------------
fun main() {
    val myHouse = House(4, 5.0)
    val myHut = Hut(2, 3.0)
    val squareCabin = SquareCabin(3, 4.0)
    val roundHut = RoundHut(2, 3.0)
    val roundTower = RoundTower(6, 3.0, 3)

    println(myHouse.description())
    println(myHut.description())
    println(squareCabin.description())
    println(roundHut.description())
    println(roundTower.description())
}
