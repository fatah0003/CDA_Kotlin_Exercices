package org.example

fun compterLettreA(texte: String): Int {
    var compteur = 0
    for (caractere in texte) {
        if (caractere == 'a') {
            compteur++
        }
    }
    return compteur
}

fun main() {
    println(compterLettreA("C'est le b-a ba"))
    println(compterLettreA("mixer"))
}
