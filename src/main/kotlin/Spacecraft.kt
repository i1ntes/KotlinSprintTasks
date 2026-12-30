fun main() {
    val spacecraft = Spacecraft("Ship", State.TAKEOFF)
    spacecraft.describe()
}

enum class State {
    TAKEOFF,
    LANDING,
    SHOOTING,
}

class Spacecraft(val name: String, val state: State) {
    fun takeOff() {
        println("$name is taking off")
        // TODO дописать больше логики
    }
    fun landing() {
        println("$name is landing")
    }
    fun shooting() {
        println("$name is Shooting")
        TODO()
    }

    fun describe() {
        when (state) {
            State.TAKEOFF -> takeOff()
            State.LANDING -> landing()
            State.SHOOTING -> shooting()
        }
    }
}
