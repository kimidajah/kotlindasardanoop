package data

open class Shape {
    open val corner : Int = -1
    open fun printName () {
        println("this is shape")
    }
}

class retangel : Shape() {
    override val corner: Int = 4
    val superParent : Int = super.corner

    override fun printName() {
        println("this is tetangle")
        super.printName()
    }
}

class triangle : Shape() {
    override val corner: Int = 5
}