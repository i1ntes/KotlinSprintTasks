fun main() {
    val crucian = Crucian("Карась")
    val duck = Duck("Утка")
    val seagull = Seagull("Чайка")
    crucian.move(crucian.name)
    duck.move(duck.name)
    seagull.move(seagull.name)
}

interface Moving {
    fun move(name: String)
}

abstract class Animal(val name: String): Moving {}

class Crucian(name: String): Animal(name), Moving {
    override fun move(name: String) {
        println("$name плавает под водой")
    }
}

class Duck(name: String): Animal(name), Moving {
    override fun move(name: String) {
        println("$name плавает над водой")
    }
}

class Seagull(name: String): Animal(name), Moving {
    override fun move(name: String) {
        println("$name летает у побережья")
    }
}