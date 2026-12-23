fun main() {
    val dice = Dice()
    println(dice.roll())
}

class Dice {
    private val sides = 6
    private var lastRoll = 0

    fun roll(): Int {
        lastRoll += (1..sides).random()
        return lastRoll
    }
}