fun main() {
    val fourSidesDice = FourSidesDice()
    val sixSidesDice = SixSidesDice()
    val eightSidesDice = EightSidesDice()
    val listOfDices = listOf<Dice>(fourSidesDice, sixSidesDice, eightSidesDice)

    for (dice in listOfDices) {
        dice.roll()
    }
}

open class Dice(private val sides: Int) {
    fun roll() {
        val lastRoll = (1..sides).random()
        println(lastRoll)
    }
}

class FourSidesDice: Dice(4) {}

class SixSidesDice : Dice(6) {}

class EightSidesDice : Dice(8) {}