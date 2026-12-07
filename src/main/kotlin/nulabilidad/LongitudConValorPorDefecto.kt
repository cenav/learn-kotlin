package nulabilidad

fun main() {
    val nombre: String? = null
    val longitud = nombre?.length ?: 0
    println(longitud)
}