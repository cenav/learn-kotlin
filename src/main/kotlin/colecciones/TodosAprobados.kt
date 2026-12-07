package colecciones

fun main() {
    println(todosAprobados(listOf(15, 12, 17)))
    println(todosAprobados(listOf(15, 8, 17)))
    println(todosAprobados(emptyList()))
}

fun todosAprobados(notas: List<Int>): Boolean {
    for (nota in notas) {
        if (nota < 11) {
            return false
        }
    }
    return true
}