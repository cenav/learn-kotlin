package colecciones

fun main() {
    println(convierteLargosEnMayuscula(listOf("Ana", "Luis", "Marta", "Carlos")))
}

fun convierteLargosEnMayuscula(
    nombres: List<String>
): List<String> {
    val mayusculas = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.length >= 5) {
            mayusculas.add(nombre.uppercase())
        }
    }
    return mayusculas
}

