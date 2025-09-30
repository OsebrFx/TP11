fun convertToInt(chaine: String): Int {
    try {
        val nombre = chaine.toInt()
        if (nombre < 0) throw IllegalArgumentException("Nombre négatif interdit")
        return nombre
    } catch (e: NumberFormatException) {
        throw IllegalArgumentException("Format de nombre invalide: $chaine")
    }
}

fun main() {
    val tests = listOf("123", "abc", "-5", "0")

    tests.forEach { test ->
        try {
            println("Conversion de '$test': ${convertToInt(test)}")
        } catch (e: IllegalArgumentException) {
            println("Conversion de '$test': ERREUR - ${e.message}")
        }
    }
}
