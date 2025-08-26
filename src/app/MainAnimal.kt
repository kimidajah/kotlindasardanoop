package app

import data.Cat
import data.Cow
import data.Dog

fun main() {
    val kucing = Cat("Ketty", 5)
    val anjing = Dog("Doggy", 12)
    val sapi = Cow("sepi", 4)

    kucing.showDetail()
    kucing.makeSound()

    anjing.showDetail()
    anjing.makeSound()

    sapi.showDetail()
    sapi.makeSound()
}