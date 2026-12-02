// Questao 6 - Soma por Linhas

fun main() {
    val matriz = arrayOf(
        intArrayOf(10, 20, 30, 40),
        intArrayOf(5, 15, 25, 35),
        intArrayOf(1, 2, 3, 4)
    )

    for (i in 0..2) {
        var soma = 0
        for (j in 0..3) {
            soma = soma + matriz[i][j]
        }
        println("Soma da linha $i = $soma")
    }
}
