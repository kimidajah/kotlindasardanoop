package app

import data.Account

fun main() {
    println("=== Demonstrasi Lazy Properties & Observable Properties ===\n")

    // Membuat instance Account
    val account = Account("John Doe")

    println("1. Account dibuat, lazy properties belum diinisialisasi")
    println("Basic info: ${account.getBasicInfo()}")
    println("Initial description: ${account.description}")
    println()

    println("2. Mengubah description (observable property)")
    account.description = "Premium savings account"
    account.description = "Premium savings account with high interest"
    println()

    println("3. Melihat history perubahan description:")
    account.getDescriptionHistory().forEach { println("   $it") }
    println()

    println("4. Mengakses accountId (lazy property pertama kali)")
    println("Account ID: ${account.accountId}")
    println()

    println("5. Mengakses accountId lagi (sudah diinisialisasi)")
    println("Account ID: ${account.accountId}")
    println()

    println("6. Mengakses email (lazy property pertama kali)")
    println("Email: ${account.email}")
    println()

    println("7. Mengakses balance (lazy property dengan simulasi database call)")
    println("Balance: ${"%.2f".format(account.balance)}")
    println()

    println("8. Mengubah description lagi dan lihat efeknya")
    account.description = "VIP premium account with exclusive benefits"
    println()

    println("9. Mengakses full info (akan trigger accountSummary)")
    println(account.getFullInfo())

    println("\n10. History lengkap perubahan description:")
    account.getDescriptionHistory().forEach { println("   $it") }

    println("\n=== Membuat Account kedua ===")
    val account2 = Account("Jane Smith")
    println("Account 2 - mengubah description beberapa kali:")
    account2.description = "Student account"
    account2.description = "Graduate student account"
    account2.description = "Alumni account"
    println("\nAccount 2 - Full Info:")
    println(account2.getFullInfo())
    println("\nAccount 2 - Description History:")
    account2.getDescriptionHistory().forEach { println("   $it") }
}