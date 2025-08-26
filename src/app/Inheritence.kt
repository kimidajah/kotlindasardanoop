package app

import data.Employee
import data.manager
import data.vicePresident

fun main() {
    var hakim = Employee("kisame")
    hakim.sayHello("itachi")

    var hilman = manager("kimid")
    hilman.sayHello("hilman")

    var alu = vicePresident("naruto")
    alu.sayHello("sasuke")
}