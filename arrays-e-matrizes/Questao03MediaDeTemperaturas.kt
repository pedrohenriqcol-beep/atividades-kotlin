// Questao 3 - Media de Temperaturas

fun main() {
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
