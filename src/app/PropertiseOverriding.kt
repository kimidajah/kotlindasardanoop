package app

import data.Shape
import  data.retangel
import data.triangle

fun main() {
    val shape = Shape()
    println(shape.corner)

    val shape2 = retangel()
    println(shape2.superParent)

    val shape3 = triangle()
    println(shape3.corner)

}