fun main() {

}

class RecipeCategory(
    val name: String = "Категории",
    val cover: Int = 1,
    val recipes: MutableList<Recipe> = mutableListOf(),
    )

class Recipe(
    val name: String = "Бургеры",
    val cover: Int = 1,
    val ingredients: MutableList<Ingredients> = mutableListOf(),
)

class Ingredients(
    val items: MutableList<String> = mutableListOf(),
)