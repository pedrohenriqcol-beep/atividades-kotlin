// Questao 9 - Identificacao de Zeros com Continue

fun main() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 12),
        intArrayOf(0, 7, 3),
        intArrayOf(8, 4, 0)
    )

    var soma = 0

    for (i in 0..2) {
        for (j in 0..2) {
            if (matriz[i][j] == 0) {
                continue
            }
            soma = soma + matriz[i][j]
        }
    }

    println("Soma dos valores maiores que zero: $soma")
}
