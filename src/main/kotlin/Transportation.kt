fun main() {
    var warehouse = 0
    var passengerStop = 0
    val passengerCar1 =  PassengerCar(3, "Honda")
    val passengerCar2 =  PassengerCar(3, "Silver")
    val cargoCar1 = Truck(1, 2000, "Truck")
    val cargoCar2 = Truck(1, 2000, "Truck2")
    passengerCar1.loading(2, 0)
    passengerCar2.loading(2, 0)
    cargoCar1.loading(1, 1000)
    cargoCar2.loading(1, 1000)
    passengerCar1.doMove(passengerCar1.canMove)
    passengerCar2.doMove(passengerCar2.canMove)
    cargoCar1.doMove(cargoCar1.canMove)
    cargoCar2.doMove(cargoCar2.canMove)
    passengerStop += passengerCar1.unloading().first
    passengerStop += passengerCar2.unloading().first
    passengerStop += cargoCar2.unloading().first
    passengerStop += cargoCar1.unloading().first
    warehouse += cargoCar1.unloading().second
    passengerStop += cargoCar2.unloading().second
}

abstract class Car(val passengerCapacity: Int = 0, val liftingCapacity: Int = 0)

class PassengerCar(
    passengerCapacity: Int = 3,
    val name: String,
) : Car(passengerCapacity), Loading, Unloading, Movement {
    private val mayLoad = 3
    private val mayLifting = 0
    var passengersInCar: Int = 0
    var cargoInCar: Int = 0
    var canMove: Boolean = false

    init {
        if (passengerCapacity > mayLoad) {
            throw IllegalArgumentException("The passenger capacity must be no more than 3 people.")
        }
        if (liftingCapacity > mayLifting) {
            throw IllegalArgumentException("Load capacity must be 0")
        }
    }

    override fun loading(passengers: Int, lifting: Int) {
        super.loading(passengers, lifting)
        if (passengers <= mayLoad && lifting <= mayLifting) {
            passengersInCar = passengers
            cargoInCar = lifting
            canMove = true
            println("Загрузил машину $name")
        } else println("Не смог загрузить машину $name")
    }

    override fun unloading(): Pair<Int, Int> {
        super.unloading()
        return Pair(passengersInCar, cargoInCar)
        passengersInCar = 0
        cargoInCar = 0
        canMove = false
    }

    override fun doMove(canMove: Boolean) {
        if (canMove) {
            println("Машина $name едет")
        }
    }
}

class Truck(
    passengerCapacity: Int = 1,
    liftingCapacity: Int = 2000,
    val name: String,
) : Car(passengerCapacity, liftingCapacity), Loading, Unloading, Movement {
    private val mayLoad = 1
    private val mayLifting = 2000
    var passengersInCar: Int = 0
    var cargoInCar: Int = 0
    var canMove: Boolean = false

    init {
        if (passengerCapacity > mayLoad) {
            throw IllegalArgumentException("The passenger capacity must be no more than 1 people.")
        }
        if (liftingCapacity > mayLifting) {
            throw IllegalArgumentException("The load capacity must not exceed 2000 kg.")
        }
    }

    override fun loading(passengers: Int, lifting: Int) {
        super.loading(passengers, lifting)
        if (passengers <= mayLoad && lifting <= mayLifting) {
            passengersInCar = passengers
            cargoInCar = lifting
            canMove = true
            println("Загрузил машину $name")
        } else println("Не смог загрузить машину $name")
    }

    override fun unloading(): Pair<Int, Int> {
        super.unloading()
        return Pair(passengersInCar, cargoInCar)
        passengersInCar = 0
        cargoInCar = 0
        canMove = false
    }

    override fun doMove(canMove: Boolean) {
        if (canMove) {
            println("Машина $name едет")
        }
    }

}


interface Movement {
    fun doMove(canMove: Boolean) {
        println("Едем")
    }
}

interface Loading {
    fun loading(passengers: Int, lifting: Int) {
        println("Проверяю, можно ли загрузить машину")
    }
}

interface Unloading {
    fun unloading(): Pair<Int, Int> {
        println("Разгрузил машину")
        return Pair(0, 0)
    }
}