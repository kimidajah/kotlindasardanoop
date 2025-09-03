package app

// File: KalkulatorSealed.kt
// Jalankan dengan: kotlinc KalkulatorSealed.kt -include-runtime -d kalkulator.jar && java -jar kalkulator.jar

// 1) Definisikan operasi sebagai sealed interface (bisa juga sealed class)
sealed interface Operasi {
    data class Tambah(val a: Double, val b: Double) : Operasi
    data class Kurang(val a: Double, val b: Double) : Operasi
    data class Kali(val a: Double, val b: Double)   : Operasi
    data class Bagi(val a: Double, val b: Double)   : Operasi
}

// 2) Definisikan hasil sebagai sealed interface juga (sukses / error)
sealed interface Hasil {
    data class Sukses(val nilai: Double) : Hasil
    data class Error(val pesan: String)  : Hasil
}

// 3) Fungsi hitung menggunakan when expression atas sealed Operasi
fun hitung(op: Operasi): Hasil = when (op) {
    is Operasi.Tambah -> Hasil.Sukses(op.a + op.b)
    is Operasi.Kurang -> Hasil.Sukses(op.a - op.b)
    is Operasi.Kali   -> Hasil.Sukses(op.a * op.b)
    is Operasi.Bagi   -> {
        if (op.b == 0.0) Hasil.Error("Pembagian dengan nol tidak diperbolehkan")
        else Hasil.Sukses(op.a / op.b)
    }
}

// 4) Fungsi render output menggunakan when expression atas sealed Hasil
fun tampilkan(hasil: Hasil): String = when (hasil) {
    is Hasil.Sukses -> "Hasil: ${hasil.nilai}"
    is Hasil.Error  -> "Error: ${hasil.pesan}"
}

// --- Contoh pemakaian ---
fun main() {
    val contoh = listOf(
        Operasi.Tambah(10.0, 5.0),
        Operasi.Kurang(10.0, 5.0),
        Operasi.Kali(10.0, 5.0),
        Operasi.Bagi(10.0, 5.0),
        Operasi.Bagi(10.0, 0.0) // contoh error
    )

    for (op in contoh) {
        val hasil = hitung(op)
        println(tampilkan(hasil))
    }
}
