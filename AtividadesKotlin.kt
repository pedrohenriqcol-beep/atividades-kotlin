import java.io.File

/* ============================================================================
 * ATIVIDADES DE KOTLIN - Desenvolvimento Mobile / Android
 * Turma SPL0790102NNA - CCP (Quinta-feira, Noite) - Prof. Emerson Domingos
 *
 * Atividades postadas em 19/11:
 *   PARTE 1 - Apostila Pratica: Arrays e Matrizes em Kotlin        (questoes 1 a 10)
 *   PARTE 2 - Apostila Pratica: Leitura e Escrita de Arquivos I/O  (questoes 1 a 10)
 *
 * Como usar: execute o arquivo e digite o numero da questao no menu.
 * ============================================================================ */

// ===========================================================================
// PARTE 1 - ARRAYS E MATRIZES
// ===========================================================================

/**
 * Questão 1 - Inversão de Vetor
 * Cria um IntArray com 6 números e inverte a ordem dos elementos
 * dentro do próprio array (in-place), usando WHILE e trocando os extremos,
 * sem criar um vetor auxiliar.
 */
fun arrays01InversaoDeVetor() {
    val numeros = intArrayOf(10, 20, 30, 40, 50, 60)

    println("Vetor original:  ${numeros.joinToString(", ")}")

    var inicio = 0
    var fim = numeros.size - 1

    while (inicio < fim) {
        // troca os extremos usando uma variável temporária simples
        val temporario = numeros[inicio]
        numeros[inicio] = numeros[fim]
        numeros[fim] = temporario

        inicio++
        fim--
    }

    println("Vetor invertido: ${numeros.joinToString(", ")}")
}

/**
 * Questão 2 - Busca e Interrupção
 * Array de String com 5 códigos de transação. Um laço FOR procura um código
 * específico; ao encontrá-lo imprime a posição e usa BREAK para interromper.
 */
fun arrays02BuscaEInterrupcao() {
    val codigos = arrayOf("TRX-001", "TRX-002", "TRX-003", "TRX-004", "TRX-005")
    val codigoProcurado = "TRX-003"

    var encontrado = false

    for (i in codigos.indices) {
        println("Verificando índice $i -> ${codigos[i]}")

        if (codigos[i] == codigoProcurado) {
            println("Código $codigoProcurado encontrado na posição $i.")
            encontrado = true
            break
        }
    }

    if (!encontrado) {
        println("Código $codigoProcurado não encontrado no array.")
    }
}

/**
 * Questão 3 - Média de Temperaturas
 * DoubleArray com as temperaturas da semana. Calcula a média geral e,
 * em um SEGUNDO laço, imprime apenas os dias (índices) acima da média.
 */
fun arrays03MediaDeTemperaturas() {
    val diasDaSemana = arrayOf("Domingo", "Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado")
    val temperaturas = doubleArrayOf(31.5, 29.0, 33.2, 34.8, 28.4, 30.1, 35.6)

    // 1º laço: acumula a soma para calcular a média
    var soma = 0.0
    for (temperatura in temperaturas) {
        soma += temperatura
    }
    val media = soma / temperaturas.size

    println("Média geral da semana: %.2f °C".format(media))
    println("--- Dias acima da média ---")

    // 2º laço: só exibe quem ficou acima da média
    for (i in temperaturas.indices) {
        if (temperaturas[i] > media) {
            println("Índice $i (${diasDaSemana[i]}): ${temperaturas[i]} °C")
        }
    }
}

/**
 * Questão 4 - Filtragem de Pares com Step
 * Array de tamanho 20 contendo os números de 1 a 20.
 * Com um laço FOR parametrizado com STEP 2, extrai e soma apenas
 * os valores localizados em ÍNDICES PARES (0, 2, 4, ...).
 */
fun arrays04FiltragemDePares() {
    // IntArray(20) { it + 1 } gera 1, 2, 3, ..., 20
    val numeros = IntArray(20) { indice -> indice + 1 }

    var soma = 0

    println("Valores localizados em índices pares:")
    for (i in 0 until numeros.size step 2) {
        println("índice $i -> ${numeros[i]}")
        soma += numeros[i]
    }

    println("Soma dos valores em índices pares: $soma")
}

/**
 * Questão 5 - Listagem com Índices
 * Usa a função .withIndex() acoplada a um laço FOR para imprimir
 * o número de ordem da tarefa (iniciando em 1) e sua descrição.
 */
fun arrays05ListagemComIndices() {
    val tarefas = arrayOf(
        "Revisar o código do app",
        "Responder mensagens dos clientes",
        "Atualizar o catálogo de produtos",
        "Estudar arrays em Kotlin",
        "Fazer backup do banco de dados"
    )

    println("=== Lista de Tarefas ===")
    for ((indice, descricao) in tarefas.withIndex()) {
        println("Tarefa ${indice + 1}: $descricao")
    }
}

/**
 * Questão 6 - Soma por Linhas
 * Matriz 3x4 de números inteiros. Calcula e imprime a soma
 * dos elementos de cada linha individualmente.
 */
fun arrays06SomaPorLinhas() {
    val matriz = arrayOf(
        intArrayOf(10, 20, 30, 40),
        intArrayOf(5, 15, 25, 35),
        intArrayOf(1, 2, 3, 4)
    )

    for (i in matriz.indices) {
        var somaDaLinha = 0

        for (j in matriz[i].indices) {
            somaDaLinha += matriz[i][j]
        }

        println("Linha $i ${matriz[i].joinToString(", ", "[", "]")} -> soma = $somaDaLinha")
    }
}

/**
 * Questão 7 - Matriz Transposta
 * A partir de uma matriz 2x3, cria e preenche sua transposta 3x2
 * (as linhas viram colunas) e exibe ambas no console.
 */
fun arrays07MatrizTransposta() {
    val original = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    val linhas = original.size          // 2
    val colunas = original[0].size      // 3

    // a transposta tem dimensão invertida: 3x2
    val transposta = Array(colunas) { IntArray(linhas) }

    for (i in 0 until linhas) {
        for (j in 0 until colunas) {
            transposta[j][i] = original[i][j]
        }
    }

    println("Matriz original (2x3):")
    exibirMatriz(original)

    println()
    println("Matriz transposta (3x2):")
    exibirMatriz(transposta)
}

fun exibirMatriz(matriz: Array<IntArray>) {
    for (linha in matriz) {
        for (valor in linha) {
            print("%4d".format(valor))
        }
        println()
    }
}

/**
 * Questão 8 - Análise de Diagonais
 * Matriz quadrada 4x4 com valores inteiros. Laços aninhados renderizam a
 * matriz no console e calculam a soma exclusiva da Diagonal Principal
 * (posições em que o índice da linha é igual ao índice da coluna).
 */
fun arrays08AnaliseDeDiagonais() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12),
        intArrayOf(13, 14, 15, 16)
    )

    var somaDiagonal = 0

    println("Matriz 4x4 (* marca a diagonal principal):")
    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            if (i == j) {
                somaDiagonal += matriz[i][j]
                print("%4d*".format(matriz[i][j]))
            } else {
                print("%4d ".format(matriz[i][j]))
            }
        }
        println()
    }

    println()
    println("Soma da Diagonal Principal: $somaDiagonal")
}

/**
 * Questão 9 - Identificação de Zeros com Continue
 * Matriz 3x3 com valores diversos e zeros. Ao avaliar um valor igual a zero,
 * a instrução CONTINUE pula a etapa; a soma acumula apenas os valores
 * maiores que zero.
 */
fun arrays09ZerosComContinue() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 12),
        intArrayOf(0, 7, 3),
        intArrayOf(8, 4, 0)
    )

    var soma = 0

    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            if (matriz[i][j] == 0) {
                println("Zero encontrado em [$i][$j] - posição ignorada (continue).")
                continue
            }

            soma += matriz[i][j]
            println("Valor ${matriz[i][j]} em [$i][$j] somado. Acumulado: $soma")
        }
    }

    println()
    println("Soma final dos valores maiores que zero: $soma")
}

/**
 * Questão 10 - Boletim de Alunos (Matriz de Desempenho)
 * Matriz Array(3) { DoubleArray(2) } representando 2 notas de cada um dos
 * 3 alunos. Calcula a média individual e, com IF/ELSE, declara aprovado
 * quando a média for >= 7.0. Ao final exibe a média geral da turma.
 */
fun arrays10BoletimDeAlunos() {
    val nomes = arrayOf("Ana", "Bruno", "Carla")

    val notas = Array(3) { DoubleArray(2) }
    notas[0][0] = 8.0; notas[0][1] = 7.5   // Ana
    notas[1][0] = 6.0; notas[1][1] = 5.5   // Bruno
    notas[2][0] = 9.5; notas[2][1] = 8.5   // Carla

    var somaDasMedias = 0.0

    println("=== Boletim da Turma ===")
    for (i in notas.indices) {
        var somaDoAluno = 0.0

        for (j in notas[i].indices) {
            somaDoAluno += notas[i][j]
        }

        val media = somaDoAluno / notas[i].size
        somaDasMedias += media

        if (media >= 7.0) {
            println("%-6s | Média: %.2f | Situação: Aprovado".format(nomes[i], media))
        } else {
            println("%-6s | Média: %.2f | Situação: Reprovado".format(nomes[i], media))
        }
    }

    val mediaGeral = somaDasMedias / notas.size
    println()
    println("Média geral da turma: %.2f".format(mediaGeral))
}

// ===========================================================================
// PARTE 2 - LEITURA E ESCRITA DE ARQUIVOS (I/O)
// ===========================================================================


/**
 * Questão 1 - Diário Digital Simples
 * Solicita ao usuário (via readln) uma frase sobre o seu dia, salva o texto
 * em diario.txt e, em seguida, lê o arquivo e exibe o conteúdo no console
 * para confirmar a gravação.
 */
fun io01DiarioDigital() {
    print("Escreva uma frase sobre o seu dia: ")
    val frase = readln()

    val arquivo = File("diario.txt")
    arquivo.writeText(frase)

    println("Texto gravado em ${arquivo.absolutePath}")
    println("--- Conteúdo lido do arquivo ---")
    println(arquivo.readText())
}


/**
 * Questão 2 - Registro Contínuo de Logs
 * Array com 4 eventos de sistema. Cada evento é gravado em uma NOVA LINHA
 * dentro de sistema.log usando appendText, ou seja, sem sobrescrever
 * os registros anteriores.
 */
fun io02RegistroDeLogs() {
    val eventos = arrayOf(
        "Sistema iniciado",
        "Usuário logado",
        "Backup concluído",
        "Sistema encerrado"
    )

    val arquivo = File("sistema.log")

    for (evento in eventos) {
        arquivo.appendText(evento + "\n")
    }

    println("${eventos.size} eventos registrados em ${arquivo.absolutePath}")
    println("--- Conteúdo atual do log ---")
    arquivo.forEachLine { linha -> println(linha) }
}


/**
 * Questão 3 - Contador de Linhas e Caracteres
 * Cria um poema.txt com pelo menos 5 linhas, verifica se o arquivo existe
 * e, caso exista, imprime quantas linhas ele possui e o total de caracteres
 * somados de todo o texto.
 */
fun io03ContadorLinhasCaracteres() {
    val arquivo = File("poema.txt")

    // cria o arquivo com 5 linhas de texto autoral
    arquivo.writeText(
        "O código acorda cedo\n" +
        "e o rio corre em silêncio\n" +
        "cada linha é um caminho\n" +
        "cada erro é um aprendizado\n" +
        "e o programa enfim respira\n"
    )

    if (arquivo.exists()) {
        val linhas = arquivo.readLines()

        var totalCaracteres = 0
        for (linha in linhas) {
            totalCaracteres += linha.length
        }

        println("Arquivo encontrado: ${arquivo.absolutePath}")
        println("Quantidade de linhas: ${linhas.size}")
        println("Total de caracteres (sem quebras de linha): $totalCaracteres")
    } else {
        println("O arquivo poema.txt não foi encontrado.")
    }
}


/**
 * Questão 4 - Filtro de Números Pares
 * Gera numeros.txt com os números de 1 a 50 (um por linha). Depois lê esse
 * arquivo e cria um segundo arquivo, pares.txt, contendo apenas os números
 * pares extraídos do primeiro.
 */
fun io04FiltroNumerosPares() {
    val origem = File("numeros.txt")
    val destino = File("pares.txt")

    // 1) gera o arquivo de origem
    val conteudo = StringBuilder()
    for (numero in 1..50) {
        conteudo.append(numero).append("\n")
    }
    origem.writeText(conteudo.toString())

    // 2) lê a origem e filtra os pares
    destino.writeText("")  // garante o arquivo limpo antes de acumular

    for (linha in origem.readLines()) {
        val numero = linha.trim().toInt()

        if (numero % 2 == 0) {
            destino.appendText(numero.toString() + "\n")
        }
    }

    println("Arquivo gerado: ${origem.absolutePath}")
    println("Arquivo filtrado: ${destino.absolutePath}")
    println("Números pares encontrados: ${destino.readLines().size}")
}


/**
 * Questão 5 - Processador de Folha de Pagamento (CSV)
 * Cria funcionarios.txt onde cada linha segue o padrão Nome;Salario.
 * Lê o arquivo, calcula a média salarial da empresa e imprime apenas
 * os nomes dos funcionários que ganham acima da média.
 */
fun io05FolhaDePagamento() {
    val arquivo = File("funcionarios.txt")

    arquivo.writeText(
        "Ana;3500.0\n" +
        "Bruno;2200.0\n" +
        "Carla;5400.0\n" +
        "Diego;1800.0\n" +
        "Elisa;4100.0\n"
    )

    val linhas = arquivo.readLines()

    // calcula a soma dos salários
    var soma = 0.0
    for (linha in linhas) {
        val colunas = linha.split(";")
        soma += colunas[1].toDouble()
    }

    val media = soma / linhas.size
    println("Média salarial da empresa: R$ %.2f".format(media))
    println("--- Acima da média ---")

    for (linha in linhas) {
        val colunas = linha.split(";")
        val nome = colunas[0]
        val salario = colunas[1].toDouble()

        if (salario > media) {
            println("$nome (R$ %.2f)".format(salario))
        }
    }
}


/**
 * Questão 6 - Validador de Senhas
 * Lê senhas.txt (6 senhas, uma por linha) utilizando forEachLine.
 * Se uma senha tiver menos de 6 caracteres ela é ignorada com CONTINUE;
 * caso contrário é gravada em senhas_aprovadas.txt.
 */
fun io06ValidadorDeSenhas() {
    val origem = File("senhas.txt")
    val aprovadas = File("senhas_aprovadas.txt")

    origem.writeText(
        "abc12\n" +
        "kotlin2026\n" +
        "123\n" +
        "senhaForte01\n" +
        "manaus\n" +
        "a1b2\n"
    )

    aprovadas.writeText("")

    origem.forEachLine { linha ->
        val senha = linha.trim()

        if (senha.length < 6) {
            println("Senha \"$senha\" ignorada (menos de 6 caracteres).")
            return@forEachLine   // equivalente ao continue dentro de forEachLine
        }

        aprovadas.appendText(senha + "\n")
        println("Senha \"$senha\" aprovada.")
    }

    println()
    println("Senhas aprovadas gravadas em ${aprovadas.absolutePath}")
}


/**
 * Questão 7 - Mesclagem de Arquivos
 * Cria turma_a.txt e turma_b.txt, cada um com 4 nomes de alunos.
 * Lê ambos os arquivos e gera um terceiro arquivo, lista_geral.txt,
 * contendo todos os alunos ordenados alfabeticamente.
 */
fun io07MesclagemDeArquivos() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val listaGeral = File("lista_geral.txt")

    turmaA.writeText("Pedro\nAna\nRafael\nBeatriz\n")
    turmaB.writeText("Carla\nDiego\nElisa\nFabio\n")

    // junta as linhas dos dois arquivos
    val todos = mutableListOf<String>()
    todos.addAll(turmaA.readLines())
    todos.addAll(turmaB.readLines())

    val ordenados = todos.sorted()

    listaGeral.writeText("")
    for (nome in ordenados) {
        listaGeral.appendText(nome + "\n")
    }

    println("Lista geral gerada em ${listaGeral.absolutePath}")
    println("--- ${ordenados.size} alunos em ordem alfabética ---")
    listaGeral.forEachLine { println(it) }
}


/**
 * Questão 8 - Boletim Escolar Persistente (Matriz -> Arquivo)
 * Matriz Array(4) { DoubleArray(3) } com 3 notas de 4 alunos e um array
 * paralelo com os nomes. Calcula a média de cada aluno e grava o relatório
 * final em boletim_final.txt no formato:
 * Aluno: [Nome] | Média: [X.X] | Situação: [Aprovado/Reprovado]
 */
fun io08BoletimPersistente() {
    val nomes = arrayOf("Ana", "Bruno", "Carla", "Diego")

    val notas = Array(4) { DoubleArray(3) }
    notas[0][0] = 8.0;  notas[0][1] = 7.0; notas[0][2] = 9.0
    notas[1][0] = 5.0;  notas[1][1] = 6.5; notas[1][2] = 4.0
    notas[2][0] = 10.0; notas[2][1] = 9.0; notas[2][2] = 8.5
    notas[3][0] = 7.0;  notas[3][1] = 6.0; notas[3][2] = 7.5

    val arquivo = File("boletim_final.txt")
    arquivo.writeText("")

    for (i in notas.indices) {
        var soma = 0.0
        for (j in notas[i].indices) {
            soma += notas[i][j]
        }

        val media = soma / notas[i].size
        val situacao = if (media >= 7.0) "Aprovado" else "Reprovado"

        val linha = "Aluno: %s | Média: %.1f | Situação: %s".format(nomes[i], media, situacao)
        arquivo.appendText(linha + "\n")
    }

    println("Boletim gravado em ${arquivo.absolutePath}")
    println("--- Conteúdo do boletim ---")
    arquivo.forEachLine { println(it) }
}


/**
 * Questão 9 - Auditoria de Estoque Crítico (Arquivo + Matriz + continue/break)
 * Lê estoque_galpao.txt (grade 3x4, valores separados por vírgula), preenche
 * uma matriz 3x4 e a percorre com laços aninhados. O valor -1 representa um
 * corredor bloqueado e é pulado com CONTINUE; o valor 0 representa ruptura de
 * estoque: imprime o alerta e usa BREAK para interromper toda a auditoria.
 */
fun io09AuditoriaEstoque() {
    val arquivo = File("estoque_galpao.txt")

    arquivo.writeText(
        "12,5,-1,8\n" +
        "7,-1,3,0\n" +
        "9,4,6,2\n"
    )

    val linhasArquivo = arquivo.readLines()
    val linhas = linhasArquivo.size
    val colunas = linhasArquivo[0].split(",").size

    // preenche a matriz a partir do arquivo
    val estoque = Array(linhas) { IntArray(colunas) }
    for (i in 0 until linhas) {
        val valores = linhasArquivo[i].split(",")
        for (j in 0 until colunas) {
            estoque[i][j] = valores[j].trim().toInt()
        }
    }

    println("Iniciando auditoria do galpão...")

    var rupturaEncontrada = false

    for (i in 0 until linhas) {
        for (j in 0 until colunas) {
            val quantidade = estoque[i][j]

            if (quantidade == -1) {
                println("Corredor bloqueado em [$i][$j] - pulando (continue).")
                continue
            }

            if (quantidade == 0) {
                println("ALERTA CRÍTICO: Ruptura de estoque na linha $i, coluna $j!")
                rupturaEncontrada = true
                break   // interrompe o laço interno (colunas)
            }

            println("Setor [$i][$j] auditado - $quantidade caixas.")
        }

        // flag para que o break também interrompa o laço externo (linhas)
        if (rupturaEncontrada) {
            println("Auditoria interrompida imediatamente.")
            break
        }
    }

    if (!rupturaEncontrada) {
        println("Auditoria concluída sem rupturas de estoque.")
    }
}


/**
 * Questão 10 - Sistema de Ranking de Jogo (Leitura, Ordenação e Atualização)
 * Cria ranking.txt com 5 jogadores no formato Jogador;Pontos. O programa lê o
 * arquivo, carrega os dados em memória, permite inserir um novo jogador e sua
 * pontuação via teclado, reordena da maior para a menor pontuação e sobrescreve
 * o arquivo mantendo apenas o Top 5 atualizado.
 */
fun io10RankingDeJogo() {
    val arquivo = File("ranking.txt")

    // cria o ranking inicial apenas se o arquivo ainda não existir
    if (!arquivo.exists()) {
        arquivo.writeText(
            "Ana;4200\n" +
            "Bruno;3800\n" +
            "Carla;3100\n" +
            "Diego;2700\n" +
            "Elisa;1500\n"
        )
    }

    // 1) carrega os dados em memória
    val nomes = mutableListOf<String>()
    val pontos = mutableListOf<Int>()

    for (linha in arquivo.readLines()) {
        if (linha.isBlank()) continue
        val colunas = linha.split(";")
        nomes.add(colunas[0])
        pontos.add(colunas[1].trim().toInt())
    }

    println("--- Ranking atual ---")
    for (i in nomes.indices) {
        println("${i + 1}. ${nomes[i]} - ${pontos[i]} pontos")
    }

    // 2) insere o novo jogador via teclado
    print("\nNome do novo jogador: ")
    val novoNome = readln()
    print("Pontuação do novo jogador: ")
    val novaPontuacao = readln().trim().toInt()

    nomes.add(novoNome)
    pontos.add(novaPontuacao)

    // 3) reordena da maior para a menor pontuação (selection sort simples)
    for (i in 0 until nomes.size - 1) {
        var maior = i
        for (j in i + 1 until nomes.size) {
            if (pontos[j] > pontos[maior]) {
                maior = j
            }
        }
        if (maior != i) {
            val pontoTemp = pontos[i]; pontos[i] = pontos[maior]; pontos[maior] = pontoTemp
            val nomeTemp = nomes[i];   nomes[i] = nomes[maior];   nomes[maior] = nomeTemp
        }
    }

    // 4) sobrescreve o arquivo mantendo apenas o Top 5
    val limite = if (nomes.size < 5) nomes.size else 5
    arquivo.writeText("")
    for (i in 0 until limite) {
        arquivo.appendText("${nomes[i]};${pontos[i]}\n")
    }

    println("\n--- Top 5 atualizado (gravado em ${arquivo.name}) ---")
    arquivo.forEachLine { println(it) }
}

// ===========================================================================
// MENU PRINCIPAL - escolha qual questao executar
// ===========================================================================

fun main() {
    println("===== ATIVIDADES DE KOTLIN =====")
    println()
    println("PARTE 1 - ARRAYS E MATRIZES")
    println(" 1  - Inversao de Vetor (while)")
    println(" 2  - Busca e Interrupcao (for + break)")
    println(" 3  - Media de Temperaturas")
    println(" 4  - Filtragem de Pares com step 2")
    println(" 5  - Listagem com Indices (.withIndex)")
    println(" 6  - Soma por Linhas (matriz 3x4)")
    println(" 7  - Matriz Transposta (2x3 -> 3x2)")
    println(" 8  - Analise de Diagonais (4x4)")
    println(" 9  - Identificacao de Zeros com continue")
    println("10  - Boletim de Alunos")
    println()
    println("PARTE 2 - LEITURA E ESCRITA DE ARQUIVOS")
    println("11  - Diario Digital Simples")
    println("12  - Registro Continuo de Logs")
    println("13  - Contador de Linhas e Caracteres")
    println("14  - Filtro de Numeros Pares")
    println("15  - Processador de Folha de Pagamento (CSV)")
    println("16  - Validador de Senhas")
    println("17  - Mesclagem de Arquivos")
    println("18  - Boletim Escolar Persistente")
    println("19  - Auditoria de Estoque Critico")
    println("20  - Sistema de Ranking de Jogo")
    println()
    print("Digite o numero da questao: ")

    val opcao = readln().trim().toIntOrNull()
    println()

    when (opcao) {
        1  -> arrays01InversaoDeVetor()
        2  -> arrays02BuscaEInterrupcao()
        3  -> arrays03MediaDeTemperaturas()
        4  -> arrays04FiltragemDePares()
        5  -> arrays05ListagemComIndices()
        6  -> arrays06SomaPorLinhas()
        7  -> arrays07MatrizTransposta()
        8  -> arrays08AnaliseDeDiagonais()
        9  -> arrays09ZerosComContinue()
        10 -> arrays10BoletimDeAlunos()
        11 -> io01DiarioDigital()
        12 -> io02RegistroDeLogs()
        13 -> io03ContadorLinhasCaracteres()
        14 -> io04FiltroNumerosPares()
        15 -> io05FolhaDePagamento()
        16 -> io06ValidadorDeSenhas()
        17 -> io07MesclagemDeArquivos()
        18 -> io08BoletimPersistente()
        19 -> io09AuditoriaEstoque()
        20 -> io10RankingDeJogo()
        else -> println("Opcao invalida. Digite um numero de 1 a 20.")
    }
}
