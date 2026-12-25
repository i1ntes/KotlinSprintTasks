fun main() {
    val ship = Ship("Ship", 25, "Port")
    ship.name = "Ship1"
}

class Ship (
    name: String,
    val averageSpeed: Int,
    val port: String,
    ) {
    var name = name
        set(value) {
            if (field != value) {
                println("Нельзя поменять имя корабля")
                println("Имя осталось: $field")
            }
        }
}