package data

import kotlin.properties.Delegates

class Account(private val name: String) {

    // Observable property untuk description
    var description: String by Delegates.observable("Default account description") { property, oldValue, newValue ->
        println("Description changed from '$oldValue' to '$newValue'")
        logDescriptionChange(oldValue, newValue)
    }

    // List untuk menyimpan history perubahan description
    private val descriptionHistory = mutableListOf<String>()

    private fun logDescriptionChange(oldValue: String, newValue: String) {
        val timestamp = System.currentTimeMillis()
        descriptionHistory.add("[$timestamp] Changed from '$oldValue' to '$newValue'")
    }

    // Method untuk melihat history perubahan description
    fun getDescriptionHistory(): List<String> = descriptionHistory.toList()

    // Lazy property untuk account ID yang di-generate berdasarkan name
    val accountId: String by lazy {
        println("Generating account ID for $name...")
        "ACC_${name.uppercase().replace(" ", "_")}_${System.currentTimeMillis() % 10000}"
    }

    // Lazy property untuk email yang dibuat berdasarkan name
    val email: String by lazy {
        println("Generating email for $name...")
        "${name.lowercase().replace(" ", ".")}@company.com"
    }

    // Lazy property untuk balance - simulasi pemanggilan database
    val balance: Double by lazy {
        println("Fetching balance from database for $name...")
        // Simulasi delay database call
        Thread.sleep(100)
        kotlin.random.Random.nextDouble(1000.0, 50000.0)
    }

    // Lazy property untuk account summary
    val accountSummary: String by lazy {
        println("Creating account summary for $name...")
        """
        |Account Summary:
        |Name: $name
        |ID: $accountId
        |Email: $email
        |Balance: ${"%.2f".format(balance)}
        |Description: $description
        """.trimMargin()
    }

    // Method untuk menampilkan informasi dasar
    fun getBasicInfo(): String = "Account holder: $name"

    // Method untuk menampilkan semua informasi (akan trigger lazy properties)
    fun getFullInfo(): String = accountSummary
}

