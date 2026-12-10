fun main() {
    val liner = Liner1()
    val cargoShip = CargoShip1()
    val iceboat = Iceboat1()
    liner.loading()
    cargoShip.loading()
    iceboat.loading()
    liner.showInfo()
    cargoShip.showInfo()
    iceboat.showInfo()
}

open class Liner1(
    open val type: String = "Liner",
    open val speed: Int = 25,
    open val passengerCapacity: Int = 6000,
    open val liftingCapacity: Int = 10000,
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
    override val type: String = "Cargo",
    override val speed: Int = 15,
    override val passengerCapacity: Int = 30,
    override val liftingCapacity: Int = 300000,
) : Liner1(type = type, speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity) {
    override fun loading() {
        println("$type: Активирует погрузочный кран")
    }
}

class Iceboat1(
    override val type: String = "Iceboat",
    override val speed: Int = 17,
    override val passengerCapacity: Int = 75,
    override val liftingCapacity: Int = 1500,
    val canChopIce: Boolean = true
) : Liner1(type = type, speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity) {
    override fun loading() {
        println("$type: Открывает ворота со стороны кормы")
    }

    override fun showInfo() {
        super.showInfo()
        println("Может колоть лед: $canChopIce")
    }
}