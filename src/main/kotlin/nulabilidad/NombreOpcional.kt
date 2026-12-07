package nulabilidad

fun main() {
    val nombre: String? = "Ana"

    if (nombre != null) {
        println(nombre.length)
    } else {
        println("No hay nombre")
    }
}
