//package data
//
//// Type alias untuk mempermudah penulisan
//typealias Email = String
//typealias UserId = String
//
//class Utilities {
//    companion object {
//        fun capitalizeWords(text: String): String {
//            return text.split(" ")
//                .joinToString(" ") { it.lowercase().replaceFirstChar { c -> c.titlecase() } }
//        }
//
//        fun generateRandomId(length: Int = 8): UserId {
//            val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
//            return (1..length)
//                .map { chars.random() }
//                .joinToString("")
//        }
//
//        fun isEmailValid(email: Email): Boolean {
//            val regex = "^[A-Za-z](.*)([@])(.+)(\\.)(.+)"
//            return regex.toRegex().matches(email)
//        }
//    }
//}