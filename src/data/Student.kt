package data

class Student(val name: String, val age: Int){}

fun Student.sayGoodBye(name: String){
    println("i'm ${this.name}, and goodbye $name and i'm age is ${this.age}")
}

val Student.upperName : String
    get() = this.name.uppercase()