package entrada

fun main() {
    println("Ingresa tu edad")
    val edad = readln().toIntOrNull()
    if (edad == null) {
        println("Edad invalida")
    } else {
        println("El proximo ano tendras ${edad + 1} anos")
    }
}