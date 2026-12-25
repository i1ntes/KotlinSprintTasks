fun main() {
    val ship = Ship("Ship", 25, "Port")
    ship.name = "Ship1"
    println(ship.name)
}

class Ship (
    name: String,
    val averageSpeed: Int,
    val port: String,
    ) {
    var name = name
        set(value) {
                println("Нельзя поменять имя корабля")
                println("Имя осталось: $field")
        }
}