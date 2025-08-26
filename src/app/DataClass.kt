package app

import data.Product

fun main() {
    val product = Product("tajos", 1000, "mainan")
    val product2 = product.copy("yakult")
    println(product)
    println(product2)
}