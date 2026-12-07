package colecciones

fun main() {
    println(sinDistinguirMayusculas(listOf("Ana", "ana", "Andrea", "Luis")))
}

fun sinDistinguirMayusculas(
    nombres: List<String>
): List<String> {
    val nuevaLista = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.startsWith("A", ignoreCase = true)) {
            nuevaLista.add(nombre)
        }
    }
    return nuevaLista
}

