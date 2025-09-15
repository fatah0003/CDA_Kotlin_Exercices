package org.example

fun quelleCategorie(age: Int): String {
    return when (age) {
        in 3..6 -> "Baby"
        in 7..8 -> "Poussin"
        in 9..10 -> "Pupille"
        in 11..12 -> "Minime"
        else -> "Cadet"
    }
}
fun main() {
    var age1 = 10;
    println(quelleCategorie(age1))
}