import java.io.File

// Questao 8 - Boletim Escolar Persistente

fun main() {
    val nomes = arrayOf("Ana", "Bruno", "Carla", "Diego")
    val notas = Array(4) { DoubleArray(3) }

    notas[0][0] = 8.0; notas[0][1] = 7.0; notas[0][2] = 9.0
    notas[1][0] = 5.0; notas[1][1] = 6.5; notas[1][2] = 4.0
    notas[2][0] = 10.0; notas[2][1] = 9.0; notas[2][2] = 8.5
    notas[3][0] = 7.0; notas[3][1] = 6.0; notas[3][2] = 7.5

    val arquivo = File("boletim_final.txt")
    arquivo.writeText("")

    for (i in 0..3) {
        val media = (notas[i][0] + notas[i][1] + notas[i][2]) / 3

        if (media >= 7.0) {
            arquivo.appendText("Aluno: ${nomes[i]} | Media: $media | Situacao: Aprovado\n")
        } else {
            arquivo.appendText("Aluno: ${nomes[i]} | Media: $media | Situacao: Reprovado\n")
        }
    }

    println(arquivo.readText())
}
