package data

class Car1 (
    paramName: String,
    paramMerk: String
) {

    init {
        println("Mobil $paramMerk dibuat")
    }

    var name : String = paramName
    var merk : String = paramMerk
}
