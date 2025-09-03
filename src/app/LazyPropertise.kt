package app

import data.Account

fun main() {
    println("=== Demonstrasi Lazy Properties ===\n")

    // Membuat instance Account
    val account = Account("Muhamad Hilman")

    println("1. Account dibuat, lazy properties belum diinisialisasi")
    println("Basic info: ${account.getBasicInfo()}")
    println()

    println("2. Mengakses accountId (lazy property pertama kali)")
    println("Account ID: ${account.accountId}")
    println()

    println("3. Mengakses accountId lagi (sudah diinisialisasi)")
    println("Account ID: ${account.accountId}")
    println()

    println("4. Mengakses email (lazy property pertama kali)")
    println("Email: ${account.email}")
    println()

    println("5. Mengakses balance (lazy property dengan simulasi database call)")
    println("Balance: ${"%.2f".format(account.balance)}")
    println()

    println("6. Mengakses full info (akan trigger accountSummary yang menggunakan properties lain)")
    println(account.getFullInfo())

    println("\n=== Membuat Account kedua ===")
    val account2 = Account("Kimid Dayo")
    println("Account 2 - Full Info:")
    println(account2.getFullInfo())
}