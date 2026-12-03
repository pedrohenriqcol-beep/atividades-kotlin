import java.io.File

// Questao 5 - Processador de Folha de Pagamento

fun main() {
    val arquivo = File("funcionarios.txt")

    arquivo.writeText("Ana;3500.0\nBruno;2200.0\nCarla;5400.0\nDiego;1800.0\nElisa;4100.0\n")

    val linhas = arquivo.readLines()
    var soma = 0.0

    for (linha in linhas) {
        val partes = linha.split(";")
        soma = soma + partes[1].toDouble()
    }

    val media = soma / linhas.size
    println("Media salarial: $media")

    for (linha in linhas) {
        val partes = linha.split(";")
        if (partes[1].toDouble() > media) {
            println(partes[0])
        }
    }
}
