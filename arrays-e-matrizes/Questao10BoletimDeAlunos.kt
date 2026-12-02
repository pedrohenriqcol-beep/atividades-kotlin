// Questao 10 - Boletim de Alunos

fun main() {
    val nomes = arrayOf("Ana", "Bruno", "Carla")
    val notas = Array(3) { DoubleArray(2) }

    notas[0][0] = 8.0
    notas[0][1] = 7.5
    notas[1][0] = 6.0
    notas[1][1] = 5.5
    notas[2][0] = 9.5
    notas[2][1] = 8.5

    var somaDasMedias = 0.0

    for (i in 0..2) {
        val media = (notas[i][0] + notas[i][1]) / 2
        somaDasMedias = somaDasMedias + media

        if (media >= 7.0) {
            println("${nomes[i]} - media $media - Aprovado")
        } else {
            println("${nomes[i]} - media $media - Reprovado")
        }
    }

    println("Media geral da turma: ${somaDasMedias / 3}")
}
