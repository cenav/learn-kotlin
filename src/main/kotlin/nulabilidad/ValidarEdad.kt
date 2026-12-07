package nulabilidad

fun main() {
    val entrada = "25"
    val edad = entrada.toIntOrNull()
    if (edad == null) {
        println("Edad invalida")
    } else {
        println("Edad ingresada: $edad")
    }
}
