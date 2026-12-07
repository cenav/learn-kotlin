package colecciones

fun main() {
    println(tieneAprobados(listOf(8, 10, 15)))
    println(tieneAprobados(listOf(8, 10)))
}

fun tieneAprobados(notas: List<Int>): Boolean {
    for (nota in notas) {
        if (nota >= 11) {
            return true
        }
    }
    return false
}