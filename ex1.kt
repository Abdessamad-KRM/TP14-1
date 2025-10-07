package Tp14v1

import kotlinx.coroutines.*

suspend fun verifierDisponibilite() {
    println("Vérification des ingrédients...")
    delay(2000)
    println("Ingrédients disponibles.")
}

suspend fun preparerCommande() {
    println("Préparation de la commande...")
    delay(5000)
    println("Commande prête.")
}

suspend fun livrerRepas() = withContext(Dispatchers.IO) {
    println("Livraison du repas...")
    delay(3000)
    println("Repas livré.")
}

fun main() = runBlocking {
    println("Début du processus de commande")

    verifierDisponibilite()
    preparerCommande()
    livrerRepas()

    println("Commande terminée.")
}
