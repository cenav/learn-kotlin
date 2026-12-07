package colecciones

fun main() {
    println(filtrarPorPrefijo(listOf("Ana", "Andrea", "Antonio", "Luis"), "An"))
}

fun filtrarPorPrefijo(
    nombres: List<String>,
    prefijo: String
): List<String> {
    val nuevaLista = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.startsWith(prefijo, ignoreCase = true)) {
            nuevaLista.add(nombre)
        }
    }
    return nuevaLista
}