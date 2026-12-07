package colecciones

fun main() {
    println(aumentarConLimite(listOf(18, 19, 20)))
}

fun aumentarConLimite(notas: List<Int>): List<Int> {
    val aumentados = mutableListOf<Int>()
    for (nota in notas) {
        if (nota < 20) {
            aumentados.add(nota + 1)
        } else {
            aumentados.add(20)
        }
    }
    return aumentados
}