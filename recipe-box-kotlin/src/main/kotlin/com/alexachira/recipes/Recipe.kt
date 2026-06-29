package com.alexachira.recipes

data class Recipe(
    val name: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val minutes: Int
) {
    fun matches(term: String): Boolean {
        val query = term.lowercase()
        return name.lowercase().contains(query) || ingredients.any { it.lowercase().contains(query) }
    }

    fun canCookWith(pantry: Set<String>): Boolean =
        ingredients.all { ingredient -> pantry.contains(ingredient.lowercase()) }
}
