fun main() {
    val order = Order(1)
    order.showInfoAboutOrder("Крем")
    val order2 = Order(2)
    order2.showInfoAboutOrder(listOf("Футболка", "Кеды", "Куртка"))
}

class Order(val orderNumber: Int,) {

    fun showInfoAboutOrder(item: String) {
        println("Номер заказа: $orderNumber\nЗаказан товар: $item")
    }
    fun showInfoAboutOrder(items: List<String>) {
        println("Номер заказа: $orderNumber\nЗаказаны следующие товары: ${items.joinToString(", ")}")
    }
}