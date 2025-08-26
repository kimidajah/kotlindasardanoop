package app

import data.Company

fun main() {
    val company1 = Company("hilman")
    val company2 = Company("hilman")

    println(company1 == company2)
}
