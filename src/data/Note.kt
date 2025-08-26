package data

import java.util.Locale
import java.util.Locale.getDefault

class Note(title: String) {

    var title: String = title
        get() {
            return field
            println("ini getter")
        }
        set(value) {
            println("ini setter")
            if (value.isNotBlank()) {
                field = value
            } else {
                println("Invalid")
            }
        }
}

class bigNode(val title: String) {
    val bigTitle : String
        get() = title.uppercase(getDefault())
}