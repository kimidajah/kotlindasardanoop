package data

open class Teacher {
    fun teach(){
        println("teach")
    }

    open protected fun speack(){
        println("aku bicara")
    }
}

class Murid() : Teacher(){
    override fun speack() {
        super.speack()
    }
}