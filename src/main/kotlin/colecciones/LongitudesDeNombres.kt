package colecciones

import kotlin.math.sign

fun main() {
    println(longitudDeNombres(listOf("Ana", "Luis", "Marta")))
}

fun longitudDeNombres(nombres: List<String>): List<Int> {
    val longitudes = mutableListOf<Int>()
    for (nombre in nombres) {
        longitudes.add(nombre.length)
    }
    return longitudes
}