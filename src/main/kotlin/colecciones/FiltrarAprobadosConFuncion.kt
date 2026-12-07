package colecciones

fun main() {
    println(filtrarAprobados(listOf(15, 8, 10, 12, 17), 15))
}

fun filtrarAprobados(notas: List<Int>, minimo: Int = 11): List<Int> {
    val aprobados = mutableListOf<Int>()
    for (nota in notas) {
        if (nota >= minimo) {
            aprobados.add(nota)
        }
    }
    return aprobados
}