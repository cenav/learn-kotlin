package nulabilidad

fun main() {
    println(primerAprobado(listOf(8, 15, 17)))
    println(primerAprobado(listOf(8, 10)))
}

fun primerAprobado(notas: List<Int>): Int? {
    // Devuelve la primera nota >= 11.
    // Después del bucle, devuelve null.
    for (nota in notas) {
        if (nota >= 11) {
            return nota
        }
    }
    return null
}
