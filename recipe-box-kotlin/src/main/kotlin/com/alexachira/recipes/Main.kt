package com.alexachira.recipes

import java.util.Scanner

fun main() {
    val book = RecipeBook.sample()
    val scanner = Scanner(System.`in`)

    println("Recipe Box Kotlin")
    printHelp()

    while (true) {
        print("> ")
        if (!scanner.hasNextLine()) break

        val input = scanner.nextLine().trim()
        if (input.isBlank()) continue

        when {
            input.equals("exit", ignoreCase = true) || input.equals("quit", ignoreCase = true) -> return
            input.equals("help", ignoreCase = true) -> printHelp()
            input.equals("list", ignoreCase = true) -> printRecipes(book.all())
            input.startsWith("search ", ignoreCase = true) -> {
                printRecipes(book.search(input.substringAfter("search ").trim()))
            }
            input.startsWith("cook ", ignoreCase = true) -> {
                val pantry = input.substringAfter("cook ")
                    .split(",")
                    .map { it.trim().lowercase() }
                    .filter { it.isNotBlank() }
                    .toSet()
                printRecipes(book.cookableWith(pantry))
            }
            input.startsWith("show ", ignoreCase = true) -> {
                val recipe = book.find(input.substringAfter("show ").trim())
                if (recipe == null) println("Recipe not found.") else printRecipe(recipe)
            }
            else -> println("Unknown command. Type help.")
        }
    }
}

private fun printRecipes(recipes: List<Recipe>) {
    if (recipes.isEmpty()) {
        println("No recipes found.")
        return
    }
    recipes.forEach { recipe ->
        println("${recipe.name} (${recipe.minutes} min): ${recipe.ingredients.joinToString(", ")}")
    }
}

private fun printRecipe(recipe: Recipe) {
    println(recipe.name)
    println("Time: ${recipe.minutes} minutes")
    println("Ingredients: ${recipe.ingredients.joinToString(", ")}")
    println("Steps:")
    recipe.steps.forEachIndexed { index, step -> println("${index + 1}. $step") }
}

private fun printHelp() {
    println("Commands: list, search TERM, cook item,item,item, show NAME, help, exit")
}
