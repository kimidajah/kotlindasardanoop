package data

// 1. Money Class - Untuk aplikasi fintech/e-commerce
data class Money(val amount: Double, val currency: String = "IDR") {
    // Operator plus untuk menambah uang
    operator fun plus(other: Money): Money {
        require(currency == other.currency) { "Cannot add different currencies" }
        return Money(amount + other.amount, currency)
    }

    // Operator minus untuk mengurangi uang
    operator fun minus(other: Money): Money {
        require(currency == other.currency) { "Cannot subtract different currencies" }
        return Money(amount - other.amount, currency)
    }

    // Operator times untuk perkalian dengan angka (diskon, pajak, dll)
    operator fun times(multiplier: Double): Money {
        return Money(amount * multiplier, currency)
    }

    // Operator compareTo untuk membandingkan nominal
    operator fun compareTo(other: Money): Int {
        require(currency == other.currency) { "Cannot compare different currencies" }
        return amount.compareTo(other.amount)
    }

    override fun toString(): String {
        return String.format("%s %.2f", currency, amount)
    }
}

// 2. Vector2D Class - Untuk game development atau UI positioning
data class Vector2D(val x: Float, val y: Float) {
    // Operator plus untuk menambah posisi
    operator fun plus(other: Vector2D): Vector2D {
        return Vector2D(x + other.x, y + other.y)
    }

    // Operator minus untuk mengurangi posisi
    operator fun minus(other: Vector2D): Vector2D {
        return Vector2D(x - other.x, y - other.y)
    }

    // Operator times untuk scaling
    operator fun times(scalar: Float): Vector2D {
        return Vector2D(x * scalar, y * scalar)
    }

    // Operator unaryMinus untuk membalik arah
    operator fun unaryMinus(): Vector2D {
        return Vector2D(-x, -y)
    }

    // Magnitude untuk menghitung jarak
    val magnitude: Float
        get() = kotlin.math.sqrt(x * x + y * y)

    override fun toString(): String = "($x, $y)"
}

// 3. Matrix Class - Untuk machine learning atau image processing
data class Matrix(val rows: Int, val cols: Int, private val data: Array<DoubleArray>) {

    constructor(rows: Int, cols: Int) : this(rows, cols, Array(rows) { DoubleArray(cols) })

    // Operator get untuk mengakses elemen matrix[i][j]
    operator fun get(row: Int, col: Int): Double {
        return data[row][col]
    }

    // Operator set untuk mengubah elemen matrix[i][j] = value
    operator fun set(row: Int, col: Int, value: Double) {
        data[row][col] = value
    }

    // Operator plus untuk penjumlahan matrix
    operator fun plus(other: Matrix): Matrix {
        require(rows == other.rows && cols == other.cols) {
            "Matrix dimensions must match for addition"
        }
        val result = Matrix(rows, cols)
        for (i in 0 until rows) {
            for (j in 0 until cols) {
                result[i, j] = this[i, j] + other[i, j]
            }
        }
        return result
    }

    // Operator times untuk perkalian matrix
    operator fun times(other: Matrix): Matrix {
        require(cols == other.rows) {
            "Number of columns in first matrix must equal number of rows in second matrix"
        }
        val result = Matrix(rows, other.cols)
        for (i in 0 until rows) {
            for (j in 0 until other.cols) {
                var sum = 0.0
                for (k in 0 until cols) {
                    sum += this[i, k] * other[k, j]
                }
                result[i, j] = sum
            }
        }
        return result
    }

    override fun toString(): String {
        return data.joinToString("\n") { row ->
            row.joinToString(" ") { "%.2f".format(it) }
        }
    }
}

// 4. Duration Class - Untuk scheduling dan time management apps
data class Duration(val seconds: Long) {

    // Factory methods untuk kemudahan
    companion object {
        fun ofMinutes(minutes: Long) = Duration(minutes * 60)
        fun ofHours(hours: Long) = Duration(hours * 3600)
        fun ofDays(days: Long) = Duration(days * 86400)
    }

    // Operator plus untuk menambah durasi
    operator fun plus(other: Duration): Duration {
        return Duration(seconds + other.seconds)
    }

    // Operator minus untuk mengurangi durasi
    operator fun minus(other: Duration): Duration {
        return Duration(seconds - other.seconds)
    }

    // Operator times untuk mengalikan durasi
    operator fun times(multiplier: Int): Duration {
        return Duration(seconds * multiplier)
    }

    // Operator compareTo untuk membandingkan durasi
    operator fun compareTo(other: Duration): Int {
        return seconds.compareTo(other.seconds)
    }

    // Properties untuk konversi
    val inMinutes: Double get() = seconds / 60.0
    val inHours: Double get() = seconds / 3600.0
    val inDays: Double get() = seconds / 86400.0

    override fun toString(): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60
        return "${hours}h ${minutes}m ${secs}s"
    }
}

// 5. RGB Color Class - Untuk aplikasi design atau image processing
data class RGBColor(val red: Int, val green: Int, val blue: Int) {

    init {
        require(red in 0..255 && green in 0..255 && blue in 0..255) {
            "Color values must be between 0 and 255"
        }
    }

    // Operator plus untuk blending warna
    operator fun plus(other: RGBColor): RGBColor {
        return RGBColor(
            minOf(255, red + other.red),
            minOf(255, green + other.green),
            minOf(255, blue + other.blue)
        )
    }

    // Operator times untuk mengatur brightness
    operator fun times(factor: Double): RGBColor {
        return RGBColor(
            (red * factor).toInt().coerceIn(0, 255),
            (green * factor).toInt().coerceIn(0, 255),
            (blue * factor).toInt().coerceIn(0, 255)
        )
    }

    // Operator invoke untuk membuat hex string
    operator fun invoke(): String {
        return "#%02X%02X%02X".format(red, green, blue)
    }

    override fun toString(): String = "RGB($red, $green, $blue)"
}

// 6. Shopping Cart Class - Untuk e-commerce
class ShoppingCart {
    private val items = mutableMapOf<String, Int>()

    // Operator plusAssign untuk menambah item
    operator fun plusAssign(item: String) {
        items[item] = items.getOrDefault(item, 0) + 1
    }

    // Operator minusAssign untuk mengurangi item
    operator fun minusAssign(item: String) {
        val currentCount = items[item] ?: 0
        if (currentCount > 1) {
            items[item] = currentCount - 1
        } else {
            items.remove(item)
        }
    }

    // Operator get untuk mengecek jumlah item
    operator fun get(item: String): Int {
        return items[item] ?: 0
    }

    // Operator contains untuk mengecek apakah item ada
    operator fun contains(item: String): Boolean {
        return items.containsKey(item)
    }

    // Operator iterator untuk looping
    operator fun iterator(): Iterator<Map.Entry<String, Int>> {
        return items.iterator()
    }

    val totalItems: Int get() = items.values.sum()

    override fun toString(): String {
        return "Cart: ${items.map { "${it.key}(${it.value})" }.joinToString(", ")}"
    }
}

