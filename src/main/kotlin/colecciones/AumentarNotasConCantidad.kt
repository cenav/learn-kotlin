package colecciones

fun main() {
    println(aumentarConCantidad(listOf(15, 18, 20), 3))
    println(aumentarConCantidad(listOf(15, 18, 20)))
}

fun aumentarConCantidad(notas: List<Int>, aumento: Int = 1): List<Int> {
    val aumentados = mutableListOf<Int>()
    for (nota in notas) {
        if (nota + aumento < 20) {
            aumentados.add(nota + aumento)
        } else {
            aumentados.add(20)
        }
    }
    return aumentados
}