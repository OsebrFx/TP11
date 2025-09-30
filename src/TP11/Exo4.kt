package TP11
fun main() {
    val pair = { n: Int -> n % 2 == 0 }
    val nombre = listOf(1,2,3,4,5,6)
    for (n in nombre) {
        if (pair(n)) {
            println("$n est pair")
        } else {
            println("$n est impair")
        }
    }
}
