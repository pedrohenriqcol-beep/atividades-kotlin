# Atividades de Kotlin — Desenvolvimento Mobile / Android

Resolução das atividades postadas em 19/11 na turma **SPL0790102NNA - CCP (Quinta-feira, Noite)**
— Prof. Emerson Domingos.

Cada questão está em um arquivo `.kt` independente, com a sua própria função `main()`
e um comentário no topo explicando o que o exercício pede.

## 📁 Estrutura

```
atividades-kotlin/
├── arrays-e-matrizes/src/          # Apostila Prática: Arrays e Matrizes em Kotlin
└── leitura-escrita-arquivos/src/   # Apostila Prática: Leitura e Escrita de Arquivos (I/O)
```

## 1. Arrays e Matrizes (10 questões)

### Bloco I — Arrays Unidimensionais
| # | Questão | Arquivo |
|---|---------|---------|
| 1 | Inversão de Vetor (`while`, troca de extremos, sem vetor auxiliar) | `Questao01InversaoDeVetor.kt` |
| 2 | Busca e Interrupção (`for` + `break`) | `Questao02BuscaEInterrupcao.kt` |
| 3 | Média de Temperaturas (`DoubleArray`, segundo laço) | `Questao03MediaDeTemperaturas.kt` |
| 4 | Filtragem de Pares com `step 2` | `Questao04FiltragemDePares.kt` |
| 5 | Listagem com Índices (`.withIndex()`) | `Questao05ListagemComIndices.kt` |

### Bloco II — Matrizes Bidimensionais
| # | Questão | Arquivo |
|---|---------|---------|
| 6 | Soma por Linhas (matriz 3x4) | `Questao06SomaPorLinhas.kt` |
| 7 | Matriz Transposta (2x3 → 3x2) | `Questao07MatrizTransposta.kt` |
| 8 | Análise de Diagonais (4x4, diagonal principal) | `Questao08AnaliseDeDiagonais.kt` |
| 9 | Identificação de Zeros com `continue` (3x3) | `Questao09ZerosComContinue.kt` |
| 10 | Boletim de Alunos (`Array(3) { DoubleArray(2) }`, `if/else`) | `Questao10BoletimDeAlunos.kt` |

## 2. Leitura e Escrita de Arquivos — I/O (10 questões)

### Nível Iniciante
| # | Questão | Arquivo |
|---|---------|---------|
| 1 | Diário Digital Simples (`readln`, `writeText`, `readText`) | `Questao01DiarioDigital.kt` |
| 2 | Registro Contínuo de Logs (`appendText`) | `Questao02RegistroDeLogs.kt` |
| 3 | Contador de Linhas e Caracteres (`exists`, `readLines`) | `Questao03ContadorLinhasCaracteres.kt` |

### Nível Intermediário
| # | Questão | Arquivo |
|---|---------|---------|
| 4 | Filtro de Números Pares (`numeros.txt` → `pares.txt`) | `Questao04FiltroNumerosPares.kt` |
| 5 | Processador de Folha de Pagamento — CSV (`split(";")`) | `Questao05FolhaDePagamento.kt` |
| 6 | Validador de Senhas (`forEachLine` + `continue`) | `Questao06ValidadorDeSenhas.kt` |
| 7 | Mesclagem de Arquivos (ordenação alfabética) | `Questao07MesclagemDeArquivos.kt` |

### Nível Avançado
| # | Questão | Arquivo |
|---|---------|---------|
| 8 | Boletim Escolar Persistente (matriz → arquivo) | `Questao08BoletimPersistente.kt` |
| 9 | Auditoria de Estoque Crítico (`continue` + `break` aninhado) | `Questao09AuditoriaEstoque.kt` |
| 10 | Sistema de Ranking de Jogo (leitura, ordenação e atualização) | `Questao10RankingDeJogo.kt` |

## ▶️ Como executar

**IntelliJ IDEA:** abra a pasta, clique na seta verde ao lado de `fun main()` do arquivo desejado.

**Terminal (kotlinc):**
```bash
kotlinc Questao01InversaoDeVetor.kt -include-runtime -d questao01.jar
java -jar questao01.jar
```

> Observação: as questões de I/O criam os arquivos `.txt`/`.log` na pasta de trabalho
> em que o programa é executado. As questões 1 e 10 de I/O leem dados do teclado.

## 📝 Observações

- Os arquivos gerados em tempo de execução (`*.txt`, `*.log`) estão no `.gitignore`.
- O código usa apenas recursos vistos em aula: `IntArray`, `DoubleArray`, `Array`,
  laços `for`/`while`, `break`, `continue`, `step`, `.withIndex()`, `if/else`
  e as funções de `kotlin.io` / `java.io.File`.
