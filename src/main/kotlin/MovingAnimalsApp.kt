fun main() {
    val crucian = Crucian("Карась")
    val duck = Duck("Утка")
    val seagull = Seagull("Чайка")
    crucian.swim(crucian.name)
    duck.swim(duck.name)
    duck.fly(duck.name)
    seagull.fly(seagull.name)
}

interface Swimming {
    fun swim(name: String)
}

interface Flying {
    fun fly(name: String)
}

abstract class Animal(val name: String)

class Crucian(name: String = "Карась"): Animal(name), Swimming {
    override fun swim(name: String) {
        println("$name плавает под водой")
    }
}

class Duck(name: String = "Утка"): Animal(name), Swimming, Flying {
    override fun swim(name: String) {
        println("$name плавает над водой")
    }

    override fun fly(name: String) {
        println("$name летает над водой")
    }
}

class Seagull(name: String = "Чайка"): Animal(name), Flying {
    override fun fly(name: String) {
        println("$name летает у побережья")
    }
}