// Questao 5 - Listagem com Indices

fun main() {
    val tarefas = arrayOf("Estudar Kotlin", "Fazer exercicios", "Revisar codigo", "Enviar atividade")

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("Tarefa ${indice + 1}: $tarefa")
    }
}
