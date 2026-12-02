import java.io.File

// Questao 6 - Validador de Senhas

fun main() {
    val origem = File("senhas.txt")
    val aprovadas = File("senhas_aprovadas.txt")

    origem.writeText("abc12\nkotlin2026\n123\nsenhaForte01\nmanaus\na1b2\n")
    aprovadas.writeText("")

    origem.forEachLine { senha ->
        if (senha.length >= 6) {
            aprovadas.appendText(senha + "\n")
        }
    }

    println(aprovadas.readText())
}
