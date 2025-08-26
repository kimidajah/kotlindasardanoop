package app

import data.Boat
import data.Car
import data.Vehicle

fun main() {
    val mobil = Car("SUZUKI", 125)
    val boat = Boat("Magazine", 200)

    mobil.move()
}