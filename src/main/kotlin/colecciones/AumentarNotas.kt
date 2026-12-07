package colecciones

fun main() {
    println(aumentarNotas(listOf(10, 14, 17)))
    println(aumentarNotas(emptyList()))
}

fun aumentarNotas(notas: List<Int>): List<Int> {
    val notasAumentar = mutableListOf<Int>()
    for (nota in notas) {
        notasAumentar.add(nota + 1)
    }
    return notasAumentar
}