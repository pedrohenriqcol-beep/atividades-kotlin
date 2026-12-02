// Questao 8 - Analise de Diagonais

fun main() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12),
        intArrayOf(13, 14, 15, 16)
    )

    var soma = 0

    for (i in 0..3) {
        for (j in 0..3) {
            print(matriz[i][j].toString() + " ")
            if (i == j) {
                soma = soma + matriz[i][j]
            }
        }
        println()
    }

    println("Soma da diagonal principal: $soma")
}
