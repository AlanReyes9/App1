package app

fun greet(name: String = "Kotlin"): String = "Hola, $name!"

fun main() {
    println(greet())
}
