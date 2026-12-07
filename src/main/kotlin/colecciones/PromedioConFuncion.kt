package colecciones

fun main() {
    println(promedioDeNotas(listOf(15, 8, 10, 12, 17)))
}

fun promedioDeNotas(notas: List<Int>): Double {
    var suma = 0.0
    for (nota in notas) {
        suma += nota
    }
    return suma / notas.size
}