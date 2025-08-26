package app

import data.Note
import data.bigNode

fun main() {

    val note = Note("Belajar Kotlin")

    println(note.title);

    val bigNode = bigNode("hilman nur")
    println(bigNode.title)
    println(bigNode.bigTitle)

}