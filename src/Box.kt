class Box<T>(val item: T) {
    fun get(): T = item
}

fun main() {
    val intBox = Box(100)
    val strBox = Box("Hello")
    println(intBox.get())
    println(strBox.get())
}