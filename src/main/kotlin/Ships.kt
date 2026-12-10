fun main() {
    val liner = Liner1()
    val cargoShip = CargoShip1("Cargo", 15, 30, 300000)
    val iceboat = Iceboat1("Iceboat", 17, 75, 1500)
    liner.loading()
    cargoShip.loading()
    iceboat.loading()
    liner.showInfo()
    cargoShip.showInfo()
    iceboat.showInfo()
}

open class Liner1(
    val type: String = "Liner",
    val speed: Int = 25,
    val passengerCapacity: Int = 6000,
    val liftingCapacity: Int = 10000,
) {
    open fun loading() {
        println("$type: Выдвигает горизонтальный трап со шкафута")
    }
    open fun showInfo() {
        println("""|Тип корабля: $type
            |Скорость: $speed
            |Вмещает пассажиров: $passengerCapacity
            |Грузоподъемность: $liftingCapacity
        """.trimMargin())
    }
}

class CargoShip1(
    type: String,
    speed: Int,
    passengerCapacity: Int,
    liftingCapacity: Int,
) : Liner1(type, speed, passengerCapacity, liftingCapacity) {
    override fun loading() {
        println("$type: Активирует погрузочный кран")
    }
}

class Iceboat1(
    type: String,
    speed: Int,
    passengerCapacity: Int,
    liftingCapacity: Int,
    val canChopIce: Boolean = true
) : Liner1(type, speed, passengerCapacity, liftingCapacity) {
    override fun loading() {
        println("$type: Открывает ворота со стороны кормы")
    }

    override fun showInfo() {
        super.showInfo()
        println("Может колоть лед: $canChopIce")
    }
}