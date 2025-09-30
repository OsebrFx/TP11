package TP11
fun main() {
    val nombre = listOf(10, 20, 30, 40, 50, 60)
    val somme = { liste: List<Int> -> liste.sum() }
    println("Somme des nombre : ${somme(nombre)}")
}