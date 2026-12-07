package colecciones

fun main() {
    println(ningunoAprobado(listOf(8, 10)))
    println(ningunoAprobado(listOf(8, 15)))
}

fun ningunoAprobado(notas: List<Int>): Boolean {
    for (nota in notas) {
        if (nota >= 11) {
            return false
        }
    }
    return true
}