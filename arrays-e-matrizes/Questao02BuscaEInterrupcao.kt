// Questao 2 - Busca e Interrupcao

fun main() {
    val codigos = arrayOf("TRX-001", "TRX-002", "TRX-003", "TRX-004", "TRX-005")
    val procurado = "TRX-003"

    for (i in 0..4) {
        if (codigos[i] == procurado) {
            println("Encontrado na posicao $i")
            break
        }
    }
}
