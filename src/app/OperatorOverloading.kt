package app

import data.Duration
import data.Matrix
import data.Money
import data.RGBColor
import data.ShoppingCart
import data.Vector2D
import kotlin.collections.component1
import kotlin.collections.component2

// Main function untuk demonstrasi
fun main() {
    println("=== OPERATOR OVERLOADING EXAMPLES ===\n")

    // 1. Money Operations
    println("1. MONEY OPERATIONS:")
    val price1 = Money(150000.0)
    val price2 = Money(75000.0)
    val total = price1 + price2
    val discount = total * 0.1 // 10% discount
    val finalPrice = total - discount

    println("Harga 1: $price1")
    println("Harga 2: $price2")
    println("Total: $total")
    println("Diskon 10%: $discount")
    println("Harga final: $finalPrice")
    println("Apakah final price > IDR 200000? ${finalPrice > Money(200000.0)}")
    println()

    // 2. Vector Operations (untuk game atau UI)
    println("2. VECTOR OPERATIONS:")
    val playerPos = Vector2D(10f, 20f)
    val movement = Vector2D(5f, -3f)
    val newPos = playerPos + movement
    val scaledMovement = movement * 2f

    println("Posisi player: $playerPos")
    println("Movement: $movement")
    println("Posisi baru: $newPos")
    println("Movement x2: $scaledMovement")
    println("Jarak dari origin: ${newPos.magnitude}")
    println()

    // 3. Matrix Operations (untuk ML atau image processing)
    println("3. MATRIX OPERATIONS:")
    val matrix1 = Matrix(2, 2)
    matrix1[0, 0] = 1.0; matrix1[0, 1] = 2.0
    matrix1[1, 0] = 3.0; matrix1[1, 1] = 4.0

    val matrix2 = Matrix(2, 2)
    matrix2[0, 0] = 5.0; matrix2[0, 1] = 6.0
    matrix2[1, 0] = 7.0; matrix2[1, 1] = 8.0

    val sum = matrix1 + matrix2
    println("Matrix 1:\n$matrix1")
    println("Matrix 2:\n$matrix2")
    println("Sum:\n$sum")
    println()

    // 4. Duration Operations (untuk scheduling apps)
    println("4. DURATION OPERATIONS:")
    val workTime = Duration.ofHours(8)
    val breakTime = Duration.ofMinutes(30)
    val totalTime = workTime + breakTime
    val overtime = Duration.ofMinutes(45)

    println("Work time: $workTime")
    println("Break time: $breakTime")
    println("Total dengan break: $totalTime")
    println("Overtime: $overtime")
    println("Total dengan overtime: ${totalTime + overtime}")
    println()

    // 5. Color Operations (untuk design apps)
    println("5. COLOR OPERATIONS:")
    val red = RGBColor(255, 0, 0)
    val green = RGBColor(0, 255, 0)
    val yellow = red + green
    val dimmedRed = red * 0.5

    println("Red: $red -> ${red()}")
    println("Green: $green -> ${green()}")
    println("Yellow (red + green): $yellow -> ${yellow()}")
    println("Dimmed red: $dimmedRed -> ${dimmedRed()}")
    println()

    // 6. Shopping Cart Operations (untuk e-commerce)
    println("6. SHOPPING CART OPERATIONS:")
    val cart = ShoppingCart()
    cart += "Laptop"
    cart += "Mouse"
    cart += "Laptop" // menambah lagi
    cart += "Keyboard"
    cart -= "Laptop" // mengurangi satu

    println("Cart contents: $cart")
    println("Jumlah Laptop: ${cart["Laptop"]}")
    println("Ada Mouse? ${"Mouse" in cart}")
    println("Total items: ${cart.totalItems}")

    println("\nItem-item dalam cart:")
    for ((item, quantity) in cart) {
        println("- $item: $quantity")
    }
}