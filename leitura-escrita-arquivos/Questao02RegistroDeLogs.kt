import java.io.File

// Questao 2 - Registro Continuo de Logs

fun main() {
    val eventos = arrayOf("Sistema iniciado", "Usuario logado", "Backup concluido", "Sistema encerrado")
    val arquivo = File("sistema.log")

    for (evento in eventos) {
        arquivo.appendText(evento + "\n")
    }

    println(arquivo.readText())
}
