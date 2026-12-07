package colecciones

fun main() {
    println(promedioSeguro(emptyList()))
    println(promedioSeguro(listOf(15, 8, 10, 12, 17)))
}

fun promedioSeguro(notas: List<Int>): Double {
    if (notas.isEmpty()) {
        return 0.0
    }
    var suma = 0.0
    for (nota in notas) {
        suma += nota
    }
    return suma / notas.size
}