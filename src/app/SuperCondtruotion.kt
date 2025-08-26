package app

import data.Customer
import data.CustomerPremium

fun main() {
    val person = Customer("hilma", "b1")
    println(person.name)

    var jalmi = CustomerPremium("bayu", "gerong", 123123)
    println(jalmi)
}