package app

import exeption.ValidationException

// File: Main.kt
fun validateInput(name: String) {
    if (name.isBlank()) {
        // melemparkan error custom
        throw ValidationException("Nama tidak boleh kosong!")
    } else if (name.length < 3) {
        throw ValidationException("Nama harus lebih dari 3 karakter!")
    }
    println("Validasi berhasil, nama: $name")
}

fun main() {
    try {
        // ubah nilai name untuk coba hasilnya
        val name = "j"
        validateInput(name)
    } catch (e: ValidationException) {
        println("Terjadi error validasi: ${e.message}")
    } catch (e: Exception) {
        println("Error umum: ${e.message}")
    } finally {
        println("Program selesai dijalankan (finally).")
    }
}
