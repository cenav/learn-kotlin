package entrada

fun main() {
    println("Ingresa tu edad")
    val edad = readln().toIntOrNull()
    if (edad == null || edad !in 0..120) {
        println("Edad inválida")
    } else {
        println("El próximo año tendrás ${edad + 1} años")
    }
}