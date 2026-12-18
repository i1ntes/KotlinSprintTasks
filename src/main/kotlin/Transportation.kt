fun main() {
    var warehouse = 0
    var passengerStop = 0

    val passengerCar1 = PassengerCar(3, "Honda")
    val passengerCar2 = PassengerCar(3, "Silver")
    val cargoCar1 = Truck(1, 2000, "Truck")
    val cargoCar2 = Truck(1, 2000, "Truck2")

    passengerCar1.loadPassengers(2)
    passengerCar2.loadPassengers(2)
    cargoCar1.loadPassengers(1)
    cargoCar2.loadPassengers(1)
    cargoCar1.loadCargo(1000)
    cargoCar2.loadCargo(1000)

    passengerCar1.doMove()
    passengerCar2.doMove()
    cargoCar1.doMove()
    cargoCar2.doMove()

    passengerStop += passengerCar1.unloadPassengers()
    passengerStop += passengerCar2.unloadPassengers()
    passengerStop += cargoCar1.unloadPassengers()
    passengerStop += cargoCar2.unloadPassengers()

    warehouse += cargoCar1.unloadCargo()
    warehouse += cargoCar2.unloadCargo()

    println("На остановке: $passengerStop пассажиров, на складе: $warehouse кг груза")
}

abstract class Car(val passengerCapacity: Int = 0, val liftingCapacity: Int = 0)

class PassengerCar(
    passengerCapacity: Int = 3,
    override val name: String,
) : Car(passengerCapacity, liftingCapacity = 0), Movement, PassengerTransport {
    override val maxPassengers: Int = passengerCapacity
    override var currentPassengers: Int = 0

    init {
        if (passengerCapacity > 3 || passengerCapacity < 0) {
            throw IllegalArgumentException("The passenger capacity must be no more than 3 people.")
        }
    }

    override fun canMove(): Boolean {
        return currentPassengers > 0
    }
}

class Truck(
    passengerCapacity: Int = 1,
    liftingCapacity: Int = 2000,
    override val name: String,
) : Car(passengerCapacity, liftingCapacity), Movement, PassengerTransport, CargoTransport {
    override val maxPassengers: Int = passengerCapacity
    override var currentPassengers: Int = 0

    override val maxCargo: Int = liftingCapacity
    override var currentCargo: Int = 0

    init {
        if (passengerCapacity > 1 || passengerCapacity < 0) {
            throw IllegalArgumentException("The passenger capacity must be no more than 1 people.")
        }
            if (liftingCapacity > 2000 || liftingCapacity < 0) {
                throw IllegalArgumentException("The load capacity must not exceed 2000 kg.")
            }
        }


    override fun canMove(): Boolean {
        return currentPassengers > 0 || currentCargo > 0
    }
}


interface Movement {
    val name: String

    fun canMove(): Boolean

    fun doMove() {
        if (canMove()) {
            println("Машина $name едет")
        } else {
            println("Машина $name не может ехать")
        }
    }
}

interface PassengerTransport {
    val maxPassengers: Int
    var currentPassengers: Int

    fun loadPassengers(count: Int): Boolean {
        println("Проверяю, можно ли загрузить пассажиров")
        val target = currentPassengers + count
        if (count < 0 || target > maxPassengers) {
            println("Не смог загрузить пассажиров")
            return false
        }
        currentPassengers = target
        println("Загрузил $currentPassengers пассажиров")
        return true
    }

    fun unloadPassengers(): Int {
        val unloaded = currentPassengers
        println("Высадил $unloaded пассажиров")
        currentPassengers = 0
        return unloaded
    }
}

interface CargoTransport {
    val maxCargo: Int
    var currentCargo: Int

    fun loadCargo(weight: Int): Boolean {
        println("Проверяю, можно ли загрузить груз")
        val target = currentCargo + weight
        if (weight < 0 || target > maxCargo) {
            println("Не смог загрузить груз")
            return false
        }
        currentCargo = target
        println("Загрузил $currentCargo кг груза")
        return true
    }

    fun unloadCargo(): Int {
        val unloaded = currentCargo
        println("Разгрузил $unloaded кг груз")
        currentCargo = 0
        return unloaded
    }
}