// Abstract class untuk semua jenis media
abstract class Media(
    val judul: String,
    val pengarang: String,
    val tahunTerbit: Int
) {
    // Fungsi abstrak yang harus diimplementasikan di subclass
    abstract fun tampilkanInfo()
}

// Subclass Buku
class Buku(
    judul: String,
    pengarang: String,
    tahunTerbit: Int,
    val jumlahHalaman: Int
) : Media(judul, pengarang, tahunTerbit) {
    override fun tampilkanInfo() {
        println("Buku: $judul oleh $pengarang, Tahun: $tahunTerbit, Halaman: $jumlahHalaman")
    }
}

// Subclass Majalah
class Majalah(
    judul: String,
    pengarang: String,
    tahunTerbit: Int,
    val edisi: Int
) : Media(judul, pengarang, tahunTerbit) {
    override fun tampilkanInfo() {
        println("Majalah: $judul oleh $pengarang, Tahun: $tahunTerbit, Edisi: $edisi")
    }
}

// Subclass Audiobook
class Audiobook(
    judul: String,
    pengarang: String,
    tahunTerbit: Int,
    val durasiMenit: Int
) : Media(judul, pengarang, tahunTerbit) {
    override fun tampilkanInfo() {
        println("Audiobook: $judul oleh $pengarang, Tahun: $tahunTerbit, Durasi: $durasiMenit menit")
    }
}

// Class tambahan untuk anggota perpustakaan
class AnggotaPerpustakaan(val nama: String, val idAnggota: Int) {
    fun infoAnggota() {
        println("Anggota: $nama, ID: $idAnggota")
    }
}

// Class tambahan untuk event perpustakaan
class Event(val namaEvent: String, val tanggal: String) {
    fun infoEvent() {
        println("Event: $namaEvent, Tanggal: $tanggal")
    }
}

// Fungsi utama
fun main() {
    // List yang bisa menampung berbagai tipe objek (Any)
    val daftarObjek: MutableList<Any> = mutableListOf(
        Buku("Kotlin untuk Pemula", "Andi", 2023, 250),
        Majalah("Tech Monthly", "Budi", 2024, 12),
        Audiobook("Belajar Kotlin", "Citra", 2022, 180),
        AnggotaPerpustakaan("Dewi", 101),
        Event("Workshop Kotlin", "2025-09-01")
    )

    // Menampilkan informasi berdasarkan tipe objek
    for (obj in daftarObjek) {
        when (obj) {
            is Media -> obj.tampilkanInfo()
            is AnggotaPerpustakaan -> obj.infoAnggota()
            is Event -> obj.infoEvent()
            else -> println("Objek tidak dikenali")
        }
    }
}
