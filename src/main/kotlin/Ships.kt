fun main() {
    val liner = Liner()
    val cargoShip = CargoShip()
    val iceboat = Iceboat()
}

open class Liner(
    open val speed: Int = 25,
    open val passengerCapacity: Int = 6000,
    open val liftingCapacity: Int = 10000,
)

class CargoShip(
    override val speed: Int = 15,
    override val passengerCapacity: Int = 30,
    override val liftingCapacity: Int = 300000,
) : Liner(speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity)

class Iceboat(
    override val speed: Int = 17,
    override val passengerCapacity: Int = 75,
    override val liftingCapacity: Int = 1500,
    val canChopIce: Boolean = true
) : Liner(speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity) {
}