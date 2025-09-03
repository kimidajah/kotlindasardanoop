package StudyKasus.ManagementSekolah

class Murid (val nama : String, val kelas: Char, val umur : Int){
    init {
        println("menggunakan primary constructor")
        println("Siswa Baru ditambahakn \nnama : $nama \nkelas : $kelas\numur : $umur\n")
    }

    constructor(nama: String, kelas: Char, umur: Int, alamat : String, nilaiRataRata: Int) : this(nama, kelas, umur){
        println("menggunakan second constructor")
        println("Siswa Baru ditambahakn \nnama : $nama \nkelas : $kelas\numur : $umur\nalamat : $alamat\nNilai Rata - rata : $nilaiRataRata\n")
    }
}

class Guru (){
    constructor(nama : String, mataPelajaran: String) : this(){
        println("menggunakan primary constructor")
        println("Guru Baru ditambahakn \nnama : $nama \nmataPelajaran : $mataPelajaran\n")
    }

    constructor(nama : String ,mataPelajaran: String, oengalamanPengajar: String, email: String) : this(){
        println("menggunakan second constructor")
        println("Guru Baru ditambahakn \nnama : $nama \nmata pelajaran : $mataPelajaran\noengalamanPengajar : $oengalamanPengajar\nemail : $email\n")
    }
}

fun main() {
//    val hilman = Murid("hilman", 'A', 21)
//    val adit = Murid("adit", 'A', 22, "Bandung barat", 90)
//
    val buIda = Guru("ida nursanti","bahasa indosenia" )
    val dianti = Guru("dianti eka", "pemograman wen", "sudah dari 2017", "dianti eka")
}

