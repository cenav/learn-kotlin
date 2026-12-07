package colecciones

fun main() {
    println(convierteMayuscula(listOf("Ana", "Luis", "Marta", "Carlos")))
}

fun convierteMayuscula(
    nombres: List<String>
): List<String> {
    val mayusculas = mutableListOf<String>()
    for (nombre in nombres) {
        mayusculas.add(nombre.uppercase())
    }
    return mayusculas
}

