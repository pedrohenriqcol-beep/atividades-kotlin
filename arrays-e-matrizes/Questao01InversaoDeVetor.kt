// Questao 1 - Inversao de Vetor

fun main() {
    val numeros = intArrayOf(10, 20, 30, 40, 50, 60)
    var inicio = 0
    var fim = 5

    while (inicio < fim) {
        val temp = numeros[inicio]
        numeros[inicio] = numeros[fim]
        numeros[fim] = temp
        inicio++
        fim--
    }

    for (n in numeros) {
        println(n)
    }
}
