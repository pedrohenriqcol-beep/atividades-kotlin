import java.io.File

// Questao 4 - Filtro de Numeros Pares

fun main() {
    val origem = File("numeros.txt")
    val destino = File("pares.txt")

    origem.writeText("")
    for (i in 1..50) {
        origem.appendText(i.toString() + "\n")
    }

    destino.writeText("")
    for (linha in origem.readLines()) {
        val numero = linha.toInt()
        if (numero % 2 == 0) {
            destino.appendText(numero.toString() + "\n")
        }
    }

    println(destino.readText())
}
