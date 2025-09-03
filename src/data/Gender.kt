package data

// Enum Class Gender
enum class Gender(val displayName: String) {
    MALE("Male"),
    FEMALE("Female");

    fun description(): String {
        return "Gender: $displayName"
    }
}