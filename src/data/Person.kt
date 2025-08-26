package data

class Person(
    var inputFirstName: String = "",
    var inputMiddleName: String = "",
    var inputlastName: String = ""
){

    fun sayHello (inputFirstName: String, inputlastName: String) : String{
        return "halo $inputFirstName $inputlastName my name is ${this.inputFirstName}"
    }

}

