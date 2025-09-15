package org.example

import kotlin.text.iterator

fun verifierADN(adn: String): Boolean {
    for (c in adn){
        if (c!='a' && c!='g' && c!='t' && c!='c'){
            return false
        }
    }
        return true
    }

fun saisirADN(): String{
    var adnSaisie = readln()
    while (verifierADN(adnSaisie) == false){
        println("saisir une sequence valide")
        adnSaisie =readln()
    }
    return adnSaisie
}

fun proportion(adn: String, sequence: String): Double {
    
}

fun main(){
//    println(verifierADN("aagtctcga"))
//    println(verifierADN("agtr"))
    saisirADN()

}