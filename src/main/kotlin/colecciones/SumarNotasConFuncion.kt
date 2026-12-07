package colecciones

fun main() {
    println(sumarNotas(listOf(15, 8, 12, 10, 17)))
}

fun sumarNotas(notas: List<Int>): Int {
    var suma = 0
    for (nota in notas) {
        suma += nota
    }
    return suma
}