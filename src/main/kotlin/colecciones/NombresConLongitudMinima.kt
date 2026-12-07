package colecciones

fun main() {
    println(filtrarPorLongitud(listOf("Ana", "Luis", "Marta", "Carlos"), 4))
}

fun filtrarPorLongitud(
    nombres: List<String>,
    minimo: Int = 5
): List<String> {
    val largos = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.length >= minimo) {
            largos.add(nombre)
        }
    }
    return largos
}