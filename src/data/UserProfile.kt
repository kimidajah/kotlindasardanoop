package data

// ===== DESTRUCTURING DECLARATION DENGAN CLASS =====

// Data class untuk User Profile (Social Media App)
data class UserProfile(
    val username: String,
    val email: String,
    val followers: Int,
    val isVerified: Boolean
)

// Data class untuk API Response
data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String,
    val statusCode: Int
)

// Data class untuk Location (Maps/Delivery App)
data class Location(
    val latitude: Double,
    val longitude: Double,
    val address: String
)

// ===== DESTRUCTURING DENGAN FUNCTION =====

// Function yang mengembalikan multiple values untuk validasi form
fun validateUserInput(email: String, password: String): Triple<Boolean, String, List<String>> {
    val errors = mutableListOf<String>()

    if (!email.contains("@")) errors.add("Email tidak valid")
    if (password.length < 8) errors.add("Password minimal 8 karakter")

    val isValid = errors.isEmpty()
    val message = if (isValid) "Validasi berhasil" else "Validasi gagal"

    return Triple(isValid, message, errors)
}

// Function untuk parsing koordinat GPS
fun parseGpsCoordinates(gpsString: String): Pair<Double, Double>? {
    return try {
        val coords = gpsString.split(",")
        if (coords.size == 2) {
            Pair(coords[0].trim().toDouble(), coords[1].trim().toDouble())
        } else null
    } catch (e: NumberFormatException) {
        null
    }
}

// Function untuk mendapatkan statistik user
fun getUserStats(userId: String): Pair<Int, Int> {
    // Simulasi database call
    val posts = (50..200).random()
    val likes = (1000..5000).random()
    return Pair(posts, likes)
}

// ===== MAIN FUNCTION - CONTOH PENGGUNAAN =====

