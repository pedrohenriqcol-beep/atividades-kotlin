// Questao 4 - Filtragem de Pares com Step

fun main() {
    val numeros = IntArray(20)

    for (i in 0..19) {
        numeros[i] = i + 1
    }

    var soma = 0
    for (i in 0..19 step 2) {
        println("indice $i vale ${numeros[i]}")
        soma = soma + numeros[i]
    }

    println("Soma: $soma")
}
