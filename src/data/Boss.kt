//package data
//
//// Outer class
//class Boss(val name: String) {
//
//    // Inner class
//    inner class Employee(val empName: String, val position: String) {
//        fun getInfo(): String {
//            // inner class bisa mengakses properti outer class (Boss)
//            return "Employee: $empName, Position: $position, Boss: ${this@Boss.name}"
//        }
//    }
//
//    fun showBossInfo() {
//        println("Boss name: $name")
//    }
//}