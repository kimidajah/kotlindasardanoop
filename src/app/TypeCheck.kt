package app

import data.Laptop
import data.handphone

fun printObject(any : Any){
    if (any is Laptop) {
        println("Laptop wirh name ${any.name}")
    }else if (any is handphone) {
        println("handphone wirh name ${any.name}")
    } else {
        println(any)
    }
}

fun printObjectWithWhen(any : Any){
    when (any) {
        is Laptop -> println("Laptop wirh name ${any.name}")
        is handphone -> println("handphone wirh name ${any.name}")
        else -> println(any)
    }
}

fun printString (any: Any) {
    val value : String? = any as? String
    println(value)
}

fun printStringSafe (any: Any) {
    val value : String? = any as? String
    println(value)
}

fun main() {
    printObject("Eko")
    printObject(123)
    printObject(Laptop("haha"))
    printObject(handphone("motorola"))

    printObjectWithWhen("Eko")
    printObjectWithWhen(123)
    printObjectWithWhen(Laptop("haha"))
    printObjectWithWhen(handphone("motorola"))

    printObject("hilman")
//    printObject(123) error

    printStringSafe("eko")
    printStringSafe(123)
}