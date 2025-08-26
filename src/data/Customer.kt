package data

open class Customer(val name : String, type : String, balance: Int) {
    constructor(name: String, type: String) : this(name, type, 10000000)
    constructor(name: String) : this(name, "M1")
}

class CustomerPremium  : Customer {
    constructor(name: String, type: String, balance: Int) : super(name, type, balance)
    constructor(name: String, type: String) : super(name, type, 10000000)
    constructor(name: String) : super(name, "M1")
}