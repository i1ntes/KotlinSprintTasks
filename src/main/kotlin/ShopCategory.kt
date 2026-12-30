fun main() {
    val tshirt = Product.addProduct("Футболка", Category.CLOTHING)
    val pen = Product.addProduct("Ручка", Category.STATIONARY)
    val chicken = Product.addProduct("Курица", Category.OTHER)

    tshirt.showInfoAbout()
    pen.showInfoAbout()
    chicken.showInfoAbout()
}

enum class Category(val categoryName: String) {
    CLOTHING("Одежда"),
    STATIONARY("Канцелярия"),
    OTHER("Другое");

    fun showCategoryName() = categoryName
}

class Product private constructor(
    private val name: String,
    private val id: Int,
    private val category: Category,
    ) {
    companion object {
        private var nextId = 1
        fun addProduct(name: String, category: Category): Product {
            require(name.isNotBlank()) { "Название обязательно" }
            return Product(name, nextId++, category)
        }
    }
    fun showInfoAbout() {
        println("Название товара: $name\nКатегория товара: ${category.showCategoryName()}\nНомер товара: $id")
    }
}