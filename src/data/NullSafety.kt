package data

class NullSafety {
}
// Data class untuk Friend
data class Friend(
    val name: String,
    val nickname: String?, // Nullable - mungkin tidak punya nickname
    val phoneNumber: String?, // Nullable - mungkin tidak ada nomor telepon
    val isOnline: Boolean = false
)

// Class untuk mengelola daftar teman
class FriendManager {

    private val friends = mutableListOf(
        Friend("Alice", "Al", "+6281234567890", true),
        Friend("Bob", null, "+6289876543210", false),
        Friend("Charlie", "Chuck", null, true),
        Friend("Diana", null, null, false)
    )

    // Mencari teman berdasarkan nama - bisa return null
    fun findFriend(name: String): Friend? {
        return friends.find { it.name.equals(name, ignoreCase = true) }
    }

    // Mendapatkan semua teman yang online
    fun getOnlineFriends(): List<Friend> {
        return friends.filter { it.isOnline }
    }

    // Menambah teman baru
    fun addFriend(friend: Friend) {
        friends.add(friend)
    }
}

// Function untuk say hello dengan null safety
class GreetingService {

    // Basic hello dengan safe call
    fun sayHello(friend: Friend?): String {
        return friend?.let { f ->
            val displayName = f.nickname ?: f.name // Gunakan nickname jika ada, kalau tidak pakai name
            "Hello, $displayName! 👋"
        } ?: "Hello, stranger! 👋" // Jika friend null
    }

    // Hello dengan informasi tambahan
    fun sayHelloWithInfo(friend: Friend?): String {
        return friend?.let { f ->
            val greeting = sayHello(f)
            val onlineStatus = if (f.isOnline) "You're online! 🟢" else "You're offline 🔴"

            // Safe call untuk phone number
            val contactInfo = f.phoneNumber?.let { phone ->
                "\nI can reach you at: $phone"
            } ?: "\nI don't have your contact info"

            "$greeting\n$onlineStatus$contactInfo"
        } ?: "I don't know who you are! 🤷‍♂️"
    }

    // Group hello untuk teman online
    fun sayHelloToOnlineFriends(friendManager: FriendManager): String {
        val onlineFriends = friendManager.getOnlineFriends()

        return if (onlineFriends.isEmpty()) {
            "No friends online right now 😢"
        } else {
            val greetings = onlineFriends.map { friend ->
                val displayName = friend.nickname ?: friend.name
                "Hello, $displayName!"
            }
            "Online friends:\n" + greetings.joinToString("\n")
        }
    }

    // Personalized hello berdasarkan waktu
    fun sayPersonalizedHello(friendName: String?, friendManager: FriendManager): String {
        // Safe parsing nama
        val name = friendName?.trim()?.takeIf { it.isNotBlank() }
            ?: return "Please tell me your name first! 😊"

        val friend = friendManager.findFriend(name)

        return friend?.let { f ->
            val displayName = f.nickname ?: f.name
            val timeGreeting = getTimeBasedGreeting()

            buildString {
                append("$timeGreeting, $displayName! ")

                // Conditional greeting berdasarkan status
                when {
                    f.isOnline -> append("Great to see you online! 🎉")
                    f.phoneNumber != null -> append("I'll call you later! 📞")
                    else -> append("Hope you're doing well! 💝")
                }
            }
        } ?: "I don't have a friend named '$name'. Would you like to add them? 🤔"
    }

    // Helper function untuk greeting berdasarkan waktu
    private fun getTimeBasedGreeting(): String {
        val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> "Good morning"
            in 12..17 -> "Good afternoon"
            in 18..21 -> "Good evening"
            else -> "Good night"
        }
    }
}

// Extension function untuk Friend dengan null safety
fun Friend?.getDisplayName(): String {
    return this?.let { it.nickname ?: it.name } ?: "Unknown"
}

fun Friend?.canContact(): Boolean {
    return this?.phoneNumber != null
}

// Utility functions
object FriendUtils {

    // Safe string validation
    fun isValidName(name: String?): Boolean {
        return name?.trim()?.isNotBlank() == true
    }

    // Safe phone number validation
    fun isValidPhoneNumber(phone: String?): Boolean {
        return phone?.let {
            it.startsWith("+") && it.length >= 10
        } ?: false
    }

    // Create friend dengan validation
    fun createFriend(name: String?, nickname: String?, phone: String?): Friend? {
        return if (isValidName(name)) {
            Friend(
                name = name!!.trim(),
                nickname = nickname?.trim()?.takeIf { it.isNotBlank() },
                phoneNumber = phone?.takeIf { isValidPhoneNumber(it) }
            )
        } else null
    }
}

// Main function untuk demo
fun main() {
    val friendManager = FriendManager()
    val greetingService = GreetingService()

    println("=== KOTLIN NULL SAFETY - FRIEND SYSTEM ===\n")

    // Test 1: Basic hello
    println("1. Basic Hello:")
    val alice = friendManager.findFriend("Alice")
    val unknown = friendManager.findFriend("Unknown")

    println(greetingService.sayHello(alice))
    println(greetingService.sayHello(unknown))
    println()

    // Test 2: Hello with info
    println("2. Hello with Info:")
    val bob = friendManager.findFriend("Bob")
    val charlie = friendManager.findFriend("Charlie")

    println(greetingService.sayHelloWithInfo(bob))
    println("\n" + greetingService.sayHelloWithInfo(charlie))
    println()

    // Test 3: Group hello
    println("3. Group Hello to Online Friends:")
    println(greetingService.sayHelloToOnlineFriends(friendManager))
    println()

    // Test 4: Personalized hello
    println("4. Personalized Hello:")
    println(greetingService.sayPersonalizedHello("alice", friendManager))
    println(greetingService.sayPersonalizedHello("", friendManager))
    println(greetingService.sayPersonalizedHello("John", friendManager))
    println()

    // Test 5: Extension functions
    println("5. Extension Functions:")
    val diana = friendManager.findFriend("Diana")
    println("Diana's display name: ${diana.getDisplayName()}")
    println("Can contact Diana: ${diana.canContact()}")
    println("Can contact Alice: ${alice.canContact()}")
    println()

    // Test 6: Adding new friend with validation
    println("6. Adding New Friend:")
    val newFriend = FriendUtils.createFriend("John", "Johnny", "+6287654321098")
    newFriend?.let {
        friendManager.addFriend(it)
        println("Added: ${greetingService.sayHello(it)}")
    } ?: println("Failed to create friend")

    // Try with invalid data
    val invalidFriend = FriendUtils.createFriend("", "Nick", "123")
    invalidFriend?.let {
        println("This shouldn't print")
    } ?: println("Invalid friend data - not added")

    println("\n=== DEMO COMPLETE ===")
}