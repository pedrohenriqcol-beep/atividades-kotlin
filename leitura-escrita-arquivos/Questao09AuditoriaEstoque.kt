import java.io.File

// Questao 9 - Auditoria de Estoque Critico

fun main() {
    val arquivo = File("estoque_galpao.txt")

    arquivo.writeText("12,5,-1,8\n7,-1,3,0\n9,4,6,2\n")

    val linhas = arquivo.readLines()
    val estoque = Array(3) { IntArray(4) }

    for (i in 0..2) {
        val partes = linhas[i].split(",")
        for (j in 0..3) {
            estoque[i][j] = partes[j].toInt()
        }
    }

    var parar = false

    for (i in 0..2) {
        for (j in 0..3) {
            if (estoque[i][j] == -1) {
                continue
            }
            if (estoque[i][j] == 0) {
                println("ALERTA CRITICO: Ruptura de estoque na linha $i, coluna $j!")
                parar = true
                break
            }
            println("Setor $i $j tem ${estoque[i][j]} caixas")
        }
        if (parar) {
            break
        }
    }
}
