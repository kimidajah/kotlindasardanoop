package data

abstract class Animal (val name: String, val age : Int){
    abstract fun makeSound()

    fun showDetail(){
        println("this animal name is $name and age $age year")
    }
}

class Dog(name: String, age: Int) : Animal(name, age) {
    override fun makeSound() {
        println("wuk! wuk! wuk!")
    }
}

class Cat(name: String, age: Int) : Animal(name, age) {
    override fun makeSound() {
        println("meawww!")
    }
}

class Cow(name: String, age: Int) : Animal(name, age) {
    override fun makeSound() {
        println("Mooooo!")
    }
}
