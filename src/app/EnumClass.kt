package app

import data.Gender

fun main() {
    val g1 = Gender.MALE
    val g2 = Gender.FEMALE

    // Menampilkan menggunakan function description
    println(g1.description())
    println(g2.description())

    // Looping semua enum values
    println("\nAll possible genders:")
    for (gender in Gender.values()) {
        println("- ${gender.name} (${gender.displayName})")
    }
}