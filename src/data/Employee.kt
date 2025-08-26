package data

open class Employee(val name: String) {
    open fun sayHello(name: String){
        println("hello $name, my name is ${this.name}")
    }
}

class manager(name: String) : Employee(name) {
    override fun sayHello(name: String) {
        println("hello $name, my mame is manager ${this.name}")
    }
}

class vicePresident(name: String) : Employee(name){
    override fun sayHello(name: String) {
        println("hello $name, my mame is president ${this.name}")
    }
}