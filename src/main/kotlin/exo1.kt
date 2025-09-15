package org.example

fun nomPrenom (prenom: String, nom: String){
    println("$prenom $nom")


}

fun soustraire(a: Int, b: Int): Int {
    println("Je soustrais $a et $b")
    return a - b

}

fun quelleHeure (heure: String = "12h00"): Unit {
    println("Il est $heure")
}

fun main(){
    nomPrenom("fatah", "ainseri")

    var resultat = soustraire(2, 1)
    println("Résultat : $resultat");

    quelleHeure();
    quelleHeure("14h00");
}