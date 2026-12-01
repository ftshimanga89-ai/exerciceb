package com.example.retourpremature

class Produit(val nom: String, val prix: Double)

fun main() {
    val ordinateurs = mapOf(
        "type ordinateur" to listOf("Lenovo", "dell", "HP", "acer"),
        "prix" to listOf(800.0, 750.0, 700.0, 600.0)
    )

    val marques = ordinateurs["type ordinateur"] as List<String>
    val prixInitiaux = ordinateurs["prix"] as List<Double>

    for (i in 0..<marques.size) {
        val marque = marques[i]
        val prixBase = prixInitiaux[i]

        val reduction = when (marque) {
            "Lenovo" -> 0.20
            "dell" -> 0.10
            "HP" -> 0.15
            "acer" -> 0.05
            else -> 0.0
        }

        val prixReduit = prixBase * (1 - reduction)
        val produit = Produit(marque, prixReduit)

        println("Marque: ${produit.nom} | Prix initial: $prixBase | Prix après réduction: ${produit.prix}")
    }
}