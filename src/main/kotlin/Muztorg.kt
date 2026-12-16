fun main() {
    val component1 = Component("Струны", 15, 1)
    val component2 = Component("Медиаторы", 67, 1)
    val component3 = Component("Палочки", 30, 3)
    val instrument = Instrument("Гитара", 3, 1)
    val itemList = mutableListOf(component1, component2, component3, instrument)
    instrument.search(itemList)
}

interface SearchForComponent {
    fun search(itemList: MutableList<Item>) {
        println("Выполняется поиск")
    }
}

abstract class Item(
    val name : String,
    val quantity: Int,
    val type: Int
)

class Component(name: String, quantity: Int, type: Int): Item(name, quantity, type) {}

class Instrument(name: String, quantity: Int, type: Int): Item(name, quantity, type), SearchForComponent {
    override fun search(itemList: MutableList<Item>) {
        super.search(itemList)
        var isSearched = false
        for (component in itemList) {
            if (component is Component && component.quantity != 0 && component.type == type) {
                isSearched = true
                println("Найден ${component.name} для вашего инструмента $name")
            }
        }
        if (!isSearched) {
            println("Для вашего инструмента компонентов не найдено")
        }
    }
}