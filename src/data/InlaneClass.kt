package data

class InlaneClass

// Deklarasi inline class
@JvmInline
value class UserId(val id: String)

// Contoh penggunaan
data class User (
    val userId: UserId,
    val name: String
)

fun printUser(user: User) {
    println("UserId: ${user.userId.id}, Name: ${user.name}")
}

fun main() {
    val userId = UserId("U123")
    val user = User(userId, "Andi")
    printUser(user)

    // Inline class tidak bisa ditukar langsung dengan String
    // val wrongUser = User("U123", "Budi") // ❌ error
    val correctUser = User(UserId("U456"), "Budi") // ✅ benar
    printUser(correctUser)
}
