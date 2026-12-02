// Questao 7 - Matriz Transposta

fun main() {
    val original = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    val transposta = Array(3) { IntArray(2) }

    for (i in 0..1) {
        for (j in 0..2) {
            transposta[j][i] = original[i][j]
        }
    }

    println("Original:")
    for (i in 0..1) {
        for (j in 0..2) {
            print(original[i][j].toString() + " ")
        }
        println()
    }

    println("Transposta:")
    for (i in 0..2) {
        for (j in 0..1) {
            print(transposta[i][j].toString() + " ")
        }
        println()
    }
}
