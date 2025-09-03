package app

import data.ApiResponse
import data.Location
import data.UserProfile
import data.getUserStats
import data.parseGpsCoordinates
import data.validateUserInput

fun main() {
    println("=== DESTRUCTURING CLASS EXAMPLES ===\n")

    // 1. Destructuring User Profile
    val user = UserProfile("john_doe", "john@example.com", 1250, true)
    val (username, email, followers, verified) = user

    println("📱 Social Media Profile:")
    println("Username: @$username")
    println("Email: $email")
    println("Followers: ${followers.toString().replace(Regex("(\\d)(?=(\\d{3})+$)"), "$1,")} followers")
    println("Status: ${if (verified) "✅ Verified" else "❌ Not Verified"}")
    println()

    // 2. Destructuring API Response
    val apiResponse = ApiResponse(true, "Data berhasil dimuat", "Success", 200)
    val (success, data, message, statusCode) = apiResponse

    println("🌐 API Response:")
    println("Status: ${if (success) "✅ Success" else "❌ Failed"} ($statusCode)")
    println("Message: $message")
    println("Data: $data")
    println()

    // 3. Destructuring Location untuk Delivery App
    val userLocation = Location(-6.2088, 106.8456, "Jakarta Pusat, DKI Jakarta")
    val (lat, lng, address) = userLocation

    println("📍 Delivery Location:")
    println("Coordinates: $lat, $lng")
    println("Address: $address")
    println()

    println("=== DESTRUCTURING FUNCTION EXAMPLES ===\n")

    // 4. Destructuring hasil validasi form
    val (isValid, validationMessage, errorList) = validateUserInput("user@gmail.com", "pass123")

    println("📝 Form Validation:")
    println("Valid: ${if (isValid) "✅ Yes" else "❌ No"}")
    println("Message: $validationMessage")
    if (errorList.isNotEmpty()) {
        println("Errors: ${errorList.joinToString(", ")}")
    }
    println()

    // 5. Destructuring GPS coordinates
    val gpsInput = "-6.2088, 106.8456"
    val coordinates = parseGpsCoordinates(gpsInput)

    coordinates?.let { (latitude, longitude) ->
        println("🗺️ GPS Parsing:")
        println("Input: $gpsInput")
        println("Parsed - Lat: $latitude, Lng: $longitude")
        println("Google Maps: https://maps.google.com/?q=$latitude,$longitude")
    }
    println()

    // 6. Destructuring user statistics
    val (totalPosts, totalLikes) = getUserStats("user123")
    println("📊 User Statistics:")
    println("Total Posts: $totalPosts")
    println("Total Likes: $totalLikes")
    println("Engagement Rate: ${(totalLikes.toDouble() / totalPosts * 100).toInt()}%")
    println()

    println("=== DESTRUCTURING DENGAN LAMBDA EXPRESSIONS ===\n")

    // 7. Lambda dengan Pair untuk processing data
    val userProfiles = listOf(
        UserProfile("alice_dev", "alice@tech.com", 2500, true),
        UserProfile("bob_designer", "bob@design.com", 1800, false),
        UserProfile("charlie_pm", "charlie@startup.com", 3200, true)
    )

    println("🔥 Top Influencers (>2000 followers):")
    userProfiles
        .filter { it.followers > 2000 }
        .map { user -> Pair(user.username, user.followers) }
        .forEach { (name, count) ->
            println("@$name - ${count.toString().replace(Regex("(\\d)(?=(\\d{3})+$)"), "$1,")} followers")
        }
    println()

    // 8. Lambda dengan Triple untuk data analytics
    val salesData = listOf(
        Triple("Mobile App", 45000, "Q1"),
        Triple("Web Platform", 32000, "Q1"),
        Triple("Mobile App", 52000, "Q2"),
        Triple("Web Platform", 38000, "Q2")
    )

    println("💰 Sales Analytics:")
    salesData.forEach { (platform, revenue, quarter) ->
        println("$quarter - $platform: $${revenue.toString().replace(Regex("(\\d)(?=(\\d{3})+$)"), "$1,")}")
    }
    println()

    // 9. Lambda dengan destructuring untuk Map operations
    val userEngagement = mapOf(
        "john_doe" to Pair(150, 4500),  // posts, likes
        "jane_tech" to Pair(89, 2800),
        "dev_mike" to Pair(220, 7200)
    )

    println("📈 Engagement Analysis:")
    userEngagement.forEach { (username, stats) ->
        val (posts, likes) = stats
        val avgLikesPerPost = likes / posts
        println("@$username: $avgLikesPerPost avg likes/post ($posts posts, $likes total likes)")
    }
    println()

    // 10. Advanced destructuring dengan nested data
    val notifications = listOf(
        Triple("like", UserProfile("sarah_art", "sarah@art.com", 890, false), System.currentTimeMillis()),
        Triple("comment", UserProfile("tech_guru", "guru@tech.com", 5600, true), System.currentTimeMillis() - 3600000),
        Triple("follow", UserProfile("design_pro", "pro@design.com", 2100, true), System.currentTimeMillis() - 7200000)
    )

    println("🔔 Recent Notifications:")
    notifications.forEach { (type, user, timestamp) ->
        val (notifUsername, _, notifFollowers, notifVerified) = user
        val timeAgo = (System.currentTimeMillis() - timestamp) / 1000 / 60 // minutes ago
        val verifiedBadge = if (notifVerified) "✅" else ""

        val action = when (type) {
            "like" -> "menyukai post Anda"
            "comment" -> "mengomentari post Anda"
            "follow" -> "mulai mengikuti Anda"
            else -> "berinteraksi dengan Anda"
        }

        println("@$notifUsername $verifiedBadge $action • ${timeAgo}m ago • $notifFollowers followers")
    }
    println()

    // 11. Destructuring dengan collection operations (Real-world e-commerce)
    val orderItems = listOf(
        Triple("iPhone 15 Pro", 15999000, 1),
        Triple("AirPods Pro", 3999000, 2),
        Triple("MacBook Air M2", 19999000, 1)
    )

    println("🛒 Order Summary:")
    var totalAmount = 0
    orderItems.forEach { (itemName, price, quantity) ->
        val subtotal = price * quantity
        totalAmount += subtotal
        println("$itemName x$quantity = Rp ${subtotal.toString().replace(Regex("(\\d)(?=(\\d{3})+$)"), "$1,")}")
    }
    println("Total: Rp ${totalAmount.toString().replace(Regex("(\\d)(?=(\\d{3})+$)"), "$1,")}")
    println()

    // 12. Destructuring dengan when expression (Modern app routing)
    val appRoutes = listOf(
        Pair("home", "Dashboard utama aplikasi"),
        Pair("profile", "Halaman profil pengguna"),
        Pair("settings", "Pengaturan aplikasi"),
        Pair("analytics", "Data analytics dan insights")
    )

    println("🧭 App Navigation:")
    appRoutes.forEach { (route, description) ->
        val emoji = when (route) {
            "home" -> "🏠"
            "profile" -> "👤"
            "settings" -> "⚙️"
            "analytics" -> "📊"
            else -> "📄"
        }
        println("$emoji /$route - $description")
    }
}

// ===== BONUS: CUSTOM DESTRUCTURING UNTUK CLASS BIASA =====

// Class biasa (bukan data class) dengan custom destructuring
class ApiEndpoint(val method: String, val url: String, val timeout: Int) {
    // Operator componentN untuk destructuring
    operator fun component1() = method
    operator fun component2() = url
    operator fun component3() = timeout
}

// Extension function untuk destructuring custom
fun demonstrateCustomDestructuring() {
    val endpoint = ApiEndpoint("POST", "/api/v1/users", 5000)
    val (httpMethod, apiUrl, timeoutMs) = endpoint

    println("🌐 API Endpoint Configuration:")
    println("Method: $httpMethod")
    println("URL: $apiUrl")
    println("Timeout: ${timeoutMs}ms")
}