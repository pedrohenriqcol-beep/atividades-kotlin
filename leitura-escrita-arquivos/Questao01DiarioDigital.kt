import java.io.File

// Questao 1 - Diario Digital Simples

fun main() {
    print("Escreva uma frase sobre o seu dia: ")
    val frase = readln()

    val arquivo = File("diario.txt")
    arquivo.writeText(frase)

    println(arquivo.readText())
}
