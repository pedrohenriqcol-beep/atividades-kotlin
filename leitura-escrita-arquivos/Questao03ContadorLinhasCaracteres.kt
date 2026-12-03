import java.io.File

// Questao 3 - Contador de Linhas e Caracteres

fun main() {
    val arquivo = File("poema.txt")

    arquivo.writeText("linha um\nlinha dois\nlinha tres\nlinha quatro\nlinha cinco\n")

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        var total = 0

        for (linha in linhas) {
            total = total + linha.length
        }

        println("Linhas: ${linhas.size}")
        println("Caracteres: $total")
    }
}
