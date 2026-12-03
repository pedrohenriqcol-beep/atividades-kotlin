import java.io.File

// Questao 10 - Sistema de Ranking de Jogo

fun main() {
    val arquivo = File("ranking.txt")

    arquivo.writeText("Ana;4200\nBruno;3800\nCarla;3100\nDiego;2700\nElisa;1500\n")

    val nomes = mutableListOf<String>()
    val pontos = mutableListOf<Int>()

    for (linha in arquivo.readLines()) {
        val partes = linha.split(";")
        nomes.add(partes[0])
        pontos.add(partes[1].toInt())
    }

    print("Nome do novo jogador: ")
    nomes.add(readln())
    print("Pontuacao: ")
    pontos.add(readln().toInt())

    for (i in 0 until nomes.size) {
        for (j in 0 until nomes.size - 1) {
            if (pontos[j] < pontos[j + 1]) {
                val p = pontos[j]
                pontos[j] = pontos[j + 1]
                pontos[j + 1] = p

                val n = nomes[j]
                nomes[j] = nomes[j + 1]
                nomes[j + 1] = n
            }
        }
    }

    arquivo.writeText("")
    for (i in 0..4) {
        arquivo.appendText("${nomes[i]};${pontos[i]}\n")
    }

    println(arquivo.readText())
}
