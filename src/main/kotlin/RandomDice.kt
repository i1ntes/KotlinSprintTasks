fun main() {
    val dice = Dice()
    dice.showRandomRoll()
}

class Dice {
    private val sides = 6
    private var lastRoll = (1..sides).random()

    fun showRandomRoll() {
        println(lastRoll)
    }
}