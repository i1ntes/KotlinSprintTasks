fun main() {
    val dice = Dice(6)
    val fourSidesDice = FourSidesDice(4)
    val eightSidesDice = EightSidesDice(8)
    val listOfDices = listOf<Dice>(dice, fourSidesDice, eightSidesDice)

    for (dice in listOfDices) {
        println(dice.roll())
    }
}

open class Dice(private val sides: Int) {
    fun roll(): Int = (1..sides).random()
}

class FourSidesDice(sides: Int) : Dice(sides) {
}

class EightSidesDice(sides: Int) : Dice(sides) {
}