package com.alexachira.recipes

class RecipeBook(private val recipes: List<Recipe>) {
    fun all(): List<Recipe> = recipes.sortedBy { it.name }

    fun search(term: String): List<Recipe> =
        recipes.filter { it.matches(term) }.sortedBy { it.name }

    fun cookableWith(pantry: Set<String>): List<Recipe> =
        recipes.filter { it.canCookWith(pantry) }.sortedBy { it.minutes }

    fun find(name: String): Recipe? =
        recipes.firstOrNull { it.name.equals(name, ignoreCase = true) }

    companion object {
        fun sample(): RecipeBook = RecipeBook(
            listOf(
                Recipe(
                    name = "Shakshuka",
                    ingredients = listOf("eggs", "tomato", "onion", "paprika"),
                    steps = listOf(
                        "Cook onion until soft.",
                        "Add tomato and paprika, then simmer until thick.",
                        "Crack in eggs and cover until set."
                    ),
                    minutes = 25
                ),
                Recipe(
                    name = "Cheese Omelet",
                    ingredients = listOf("eggs", "cheese", "butter"),
                    steps = listOf(
                        "Whisk eggs.",
                        "Cook eggs in butter over medium heat.",
                        "Add cheese, fold, and serve."
                    ),
                    minutes = 10
                ),
                Recipe(
                    name = "Tomato Rice",
                    ingredients = listOf("rice", "tomato", "garlic", "olive oil"),
                    steps = listOf(
                        "Toast rice with garlic in olive oil.",
                        "Add tomato and water.",
                        "Simmer until the rice is tender."
                    ),
                    minutes = 30
                ),
                Recipe(
                    name = "Bean Tacos",
                    ingredients = listOf("tortilla", "beans", "onion", "cheese"),
                    steps = listOf(
                        "Warm tortillas.",
                        "Mash beans with onion.",
                        "Fill tortillas and top with cheese."
                    ),
                    minutes = 15
                )
            )
        )
    }
}
