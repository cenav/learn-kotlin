package entrada

fun main() {
    println("Ingresa tu edad")
    var edad = readln().toIntOrNull()
    while (edad == null || edad !in 0..120) {
        println("Edad inválida")
        println("Ingresa tu edad")
        edad = readln().toIntOrNull()
    }
    println("El próximo año tendrás ${edad + 1} años")
}