package data

// abstrak class vehicle
abstract class Vehicle (val name : String, val speed : Int){

    // abstract method: harus di implementasikan oleh sub class
    abstract fun move()

    // concarate method: bisa langsung digunakan oleh sub class
    fun showInfo() {
        println("Nama Kendaraan $name, Dengan kecepatan $speed Km/Jam")
    }
}

// Subclass Car
class Car(name : String, speed: Int) : Vehicle(name, speed){
    override fun move() {
        println("$name sedang berjalan di jalan dengan kecepatan $speed")
    }
}

// Subclass Boat
class Boat(name: String, speed: Int) : Vehicle(name, speed) {
    override fun move() {
        println("$name sedang berjalan di jalan dengan kecepatan $speed")
    }
}