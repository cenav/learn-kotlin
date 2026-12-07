package colecciones

fun main() {
    val notas = listOf(15, 8, 10, 12, 17)
    println(contarAprobados(notas))
    println(contarAprobados(notas, 15))
}

fun contarAprobados(notas: List<Int>, minimo: Int = 11): Int {
    var aprobados = 0
    for (nota in notas) {
        if (nota >= minimo) {
            aprobados++
        }
    }
    return aprobados
}