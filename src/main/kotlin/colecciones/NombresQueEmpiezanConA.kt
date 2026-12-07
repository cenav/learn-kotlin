package colecciones

fun main() {
    println(empiezaConA(listOf("Ana", "Luis", "Andrea", "Carlos")))
}

fun empiezaConA(
    nombres: List<String>
): List<String> {
    val nuevaLista = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.startsWith("A")) {
            nuevaLista.add(nombre)
        }
    }
    return nuevaLista
}

