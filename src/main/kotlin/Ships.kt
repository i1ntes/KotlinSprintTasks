fun main() {
    val liner = Liner()
    val cargoShip = CargoShip()
    val iceboat = Iceboat()
}

open class Liner(
    speed: Int = 25,
    passengerCapacity: Int = 6000,
    liftingCapacity: Int = 10000,
)

class CargoShip(
    speed: Int = 15,
    passengerCapacity: Int = 30,
    liftingCapacity: Int = 300000,
) : Liner(speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity)

class Iceboat(
    speed: Int = 17,
    passengerCapacity: Int = 75,
    liftingCapacity: Int = 1500,
    canChopIce: Boolean = true
) : Liner(speed = speed, passengerCapacity = passengerCapacity, liftingCapacity = liftingCapacity) {
    fun ChopIce(canChopIce: Boolean) {
        if (canChopIce) println("Колет лед")
    }
}