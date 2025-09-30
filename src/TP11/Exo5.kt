package TP11
fun division(ma9soum: Int, ma9soum3alayh: Int): Int? {
    return try {
        ma9soum / ma9soum3alayh
    } catch (e: ArithmeticException) {
        println("Ereur : interdie division par 0")
        null
    }
}
fun main() {
    println("1 / 2 = ${division(10, 2)}")
    println("2 / 0 = ${division(5, 0)}")
}