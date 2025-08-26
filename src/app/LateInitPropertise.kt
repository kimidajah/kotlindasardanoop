package app

import data.Television

fun main() {
    val tv = Television()
    tv.initTelevision("samasung")
    println(tv.name)
}