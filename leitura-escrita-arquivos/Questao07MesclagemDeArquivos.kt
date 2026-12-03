import java.io.File

// Questao 7 - Mesclagem de Arquivos

fun main() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val geral = File("lista_geral.txt")

    turmaA.writeText("Pedro\nAna\nRafael\nBeatriz\n")
    turmaB.writeText("Carla\nDiego\nElisa\nFabio\n")

    val todos = turmaA.readLines() + turmaB.readLines()
    val ordenados = todos.sorted()

    geral.writeText("")
    for (nome in ordenados) {
        geral.appendText(nome + "\n")
    }

    println(geral.readText())
}
