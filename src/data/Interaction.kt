package data

interface Interaction {
    val name : String
    fun sayHello(name: String){
        println("halo $name, saya ${this.name}")
    }
}

interface Run {
    fun run(){
        println("run")
    }
}

interface Go: Run {
    fun Go(){
        println("Go!")
    }
}

interface MoveA {
    fun move(){
        println("move a")
    }
}

interface MoveB{
    fun move(){
        println("move B")
    }
}

class Human (override val name: String) : Interaction, Go, MoveB, MoveA {
    override fun move() {
        super<MoveB>.move()
        super<MoveA>.move()
    }
}