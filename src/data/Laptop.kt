package data

class Laptop(val name: String)

open class handphone (val name : String)

class smartPhone (name : String, val ram : String): handphone(name)

