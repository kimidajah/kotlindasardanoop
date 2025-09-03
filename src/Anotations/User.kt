package Anotations

data class User(
    @NotBlank(message = "Username wajib diisi")
    val username: String,

    @NotBlank(message = "Password wajib diisi")
    @MinLength(6, message = "Password minimal 6 karakter")
    val password: String
)

