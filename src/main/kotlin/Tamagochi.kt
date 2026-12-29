fun main() {
    val cat = Cat("Кошка")
    val dog = Dog("Собака")
    val fox = Fox("Лиса")
    val listOfTamagochi = listOf<Tamagochi>(cat, dog, fox)
    for (tamagochi in listOfTamagochi) {
        tamagochi.eat()
    }
}

open class Tamagochi(val name: String) {
    open fun eat() {
        println("$name -> ест")
    }
    fun sleep() {
        println("$name -> спит")
    }
}

class Cat(name: String) : Tamagochi(name) {
    override fun eat() {
        println("$name -> ест рыбу")
    }
}

class Dog(name: String) : Tamagochi(name) {
    override fun eat() {
        println("$name -> ест кость")
    }
}

class Fox(name: String) : Tamagochi(name) {
    override fun eat() {
        println("$name -> ест ягоды")
    }
}
