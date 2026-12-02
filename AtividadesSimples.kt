import java.io.File

// ATIVIDADES DE KOTLIN - versao simples
// Parte 1: Arrays e Matrizes (1 a 10)
// Parte 2: Leitura e Escrita de Arquivos (11 a 20)

// ---------- 1. Inversao de vetor ----------
fun questao1() {
    val numeros = intArrayOf(10, 20, 30, 40, 50, 60)
    var inicio = 0
    var fim = 5

    while (inicio < fim) {
        val temp = numeros[inicio]
        numeros[inicio] = numeros[fim]
        numeros[fim] = temp
        inicio++
        fim--
    }

    for (n in numeros) {
        println(n)
    }
}

// ---------- 2. Busca e interrupcao ----------
fun questao2() {
    val codigos = arrayOf("TRX-001", "TRX-002", "TRX-003", "TRX-004", "TRX-005")
    val procurado = "TRX-003"

    for (i in 0..4) {
        if (codigos[i] == procurado) {
            println("Encontrado na posicao $i")
            break
        }
    }
}

// ---------- 3. Media de temperaturas ----------
fun questao3() {
    val temperaturas = doubleArrayOf(31.5, 29.0, 33.2, 34.8, 28.4, 30.1, 35.6)
    var soma = 0.0

    for (t in temperaturas) {
        soma = soma + t
    }

    val media = soma / 7
    println("Media: $media")

    for (i in 0..6) {
        if (temperaturas[i] > media) {
            println("Dia $i ficou acima da media: ${temperaturas[i]}")
        }
    }
}

// ---------- 4. Filtragem de pares com step ----------
fun questao4() {
    val numeros = IntArray(20)

    for (i in 0..19) {
        numeros[i] = i + 1
    }

    var soma = 0
    for (i in 0..19 step 2) {
        println("indice $i vale ${numeros[i]}")
        soma = soma + numeros[i]
    }

    println("Soma: $soma")
}

// ---------- 5. Listagem com indices ----------
fun questao5() {
    val tarefas = arrayOf("Estudar Kotlin", "Fazer exercicios", "Revisar codigo", "Enviar atividade")

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("Tarefa ${indice + 1}: $tarefa")
    }
}

// ---------- 6. Soma por linhas ----------
fun questao6() {
    val matriz = arrayOf(
        intArrayOf(10, 20, 30, 40),
        intArrayOf(5, 15, 25, 35),
        intArrayOf(1, 2, 3, 4)
    )

    for (i in 0..2) {
        var soma = 0
        for (j in 0..3) {
            soma = soma + matriz[i][j]
        }
        println("Soma da linha $i = $soma")
    }
}

// ---------- 7. Matriz transposta ----------
fun questao7() {
    val original = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    val transposta = Array(3) { IntArray(2) }

    for (i in 0..1) {
        for (j in 0..2) {
            transposta[j][i] = original[i][j]
        }
    }

    println("Original:")
    for (i in 0..1) {
        for (j in 0..2) {
            print(original[i][j].toString() + " ")
        }
        println()
    }

    println("Transposta:")
    for (i in 0..2) {
        for (j in 0..1) {
            print(transposta[i][j].toString() + " ")
        }
        println()
    }
}

// ---------- 8. Diagonal principal ----------
fun questao8() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12),
        intArrayOf(13, 14, 15, 16)
    )

    var soma = 0

    for (i in 0..3) {
        for (j in 0..3) {
            print(matriz[i][j].toString() + " ")
            if (i == j) {
                soma = soma + matriz[i][j]
            }
        }
        println()
    }

    println("Soma da diagonal principal: $soma")
}

// ---------- 9. Zeros com continue ----------
fun questao9() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 12),
        intArrayOf(0, 7, 3),
        intArrayOf(8, 4, 0)
    )

    var soma = 0

    for (i in 0..2) {
        for (j in 0..2) {
            if (matriz[i][j] == 0) {
                continue
            }
            soma = soma + matriz[i][j]
        }
    }

    println("Soma dos valores maiores que zero: $soma")
}

// ---------- 10. Boletim de alunos ----------
fun questao10() {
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

// ---------- 11. Diario digital ----------
fun questao11() {
    print("Escreva uma frase sobre o seu dia: ")
    val frase = readln()

    val arquivo = File("diario.txt")
    arquivo.writeText(frase)

    println(arquivo.readText())
}

// ---------- 12. Registro de logs ----------
fun questao12() {
    val eventos = arrayOf("Sistema iniciado", "Usuario logado", "Backup concluido", "Sistema encerrado")
    val arquivo = File("sistema.log")

    for (evento in eventos) {
        arquivo.appendText(evento + "\n")
    }

    println(arquivo.readText())
}

// ---------- 13. Contador de linhas e caracteres ----------
fun questao13() {
    val arquivo = File("poema.txt")

    arquivo.writeText("linha um\nlinha dois\nlinha tres\nlinha quatro\nlinha cinco\n")

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        var total = 0

        for (linha in linhas) {
            total = total + linha.length
        }

        println("Linhas: ${linhas.size}")
        println("Caracteres: $total")
    }
}

// ---------- 14. Filtro de numeros pares ----------
fun questao14() {
    val origem = File("numeros.txt")
    val destino = File("pares.txt")

    origem.writeText("")
    for (i in 1..50) {
        origem.appendText(i.toString() + "\n")
    }

    destino.writeText("")
    for (linha in origem.readLines()) {
        val numero = linha.toInt()
        if (numero % 2 == 0) {
            destino.appendText(numero.toString() + "\n")
        }
    }

    println(destino.readText())
}

// ---------- 15. Folha de pagamento ----------
fun questao15() {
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

// ---------- 16. Validador de senhas ----------
fun questao16() {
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

// ---------- 17. Mesclagem de arquivos ----------
fun questao17() {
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

// ---------- 18. Boletim persistente ----------
fun questao18() {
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

// ---------- 19. Auditoria de estoque ----------
fun questao19() {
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

// ---------- 20. Ranking do jogo ----------
fun questao20() {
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

fun main() {
    println("--- Questao 1 ---");  questao1()
    println("--- Questao 2 ---");  questao2()
    println("--- Questao 3 ---");  questao3()
    println("--- Questao 4 ---");  questao4()
    println("--- Questao 5 ---");  questao5()
    println("--- Questao 6 ---");  questao6()
    println("--- Questao 7 ---");  questao7()
    println("--- Questao 8 ---");  questao8()
    println("--- Questao 9 ---");  questao9()
    println("--- Questao 10 ---"); questao10()
    println("--- Questao 11 ---"); questao11()
    println("--- Questao 12 ---"); questao12()
    println("--- Questao 13 ---"); questao13()
    println("--- Questao 14 ---"); questao14()
    println("--- Questao 15 ---"); questao15()
    println("--- Questao 16 ---"); questao16()
    println("--- Questao 17 ---"); questao17()
    println("--- Questao 18 ---"); questao18()
    println("--- Questao 19 ---"); questao19()
    println("--- Questao 20 ---"); questao20()
}
