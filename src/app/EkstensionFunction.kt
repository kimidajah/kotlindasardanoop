package app

import data.Student
import data.sayGoodBye
import data.upperName

fun main() {
    val student = Student("hilman", 21)
    student.sayGoodBye("jhonson")
    println(student.upperName)
}