package TP11
fun main() {
    val nombres = List(10) { (1..20).random() }

    println("La liste des nombres : $nombres")
    val pairs = nombres.filter { it % 2 == 0 }
    val impairs = nombres.filter { it % 2 != 0 }
    val superieurs = nombres.filter { it > 10 }
    println("Les nombres pairs sont : $pairs")
    println("Les nombres impairs sont : $impairs")
    println("Les nombres supérieurs à 10 sont : $superieurs")
}

