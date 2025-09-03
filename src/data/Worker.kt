package data

// Interface
interface Worker {
    fun work()
    fun takeBreak()
}

// Implementasi pertama
class Developer : Worker {
    override fun work() = println("Menulis kode...")
    override fun takeBreak() = println("Ngopi sebentar ☕")
}

// Implementasi kedua
class Designer : Worker {
    override fun work() = println("Membuat desain UI/UX...")
    override fun takeBreak() = println("Menggambar doodle ✏️")
}

// Class Boss yang mendelegasikan tugas ke Worker
class Boss(worker: Worker) : Worker by worker

fun main() {
    val dev = Developer()
    val designer = Designer()

    val boss1 = Boss(dev)
    boss1.work()        // 👉 Output: Menulis kode...
    boss1.takeBreak()   // 👉 Output: Ngopi sebentar ☕

    val boss2 = Boss(designer)
    boss2.work()        // 👉 Output: Membuat desain UI/UX...
    boss2.takeBreak()   // 👉 Output: Menggambar doodle ✏️
}
