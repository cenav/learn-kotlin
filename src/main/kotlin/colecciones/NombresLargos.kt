package colecciones

fun main() {
    println(nombresLargos(listOf("Ana", "Luis", "Marta", "Carlos")))
}

fun nombresLargos(nombres: List<String>): List<String> {
    val largos = mutableListOf<String>()
    for (nombre in nombres) {
        if (nombre.length >= 5) {
            largos.add(nombre)
        }
    }

    return largos
}