fun main() {
    val screen1 = Screen(Circle())
    val screen2 = Screen(Dot())
    val screen3 = Screen(Square())
    val drow1 = screen1.draw(1, 2.5f)
    val drow2 = screen2.draw(2, 3.5f)
    val drow3 = screen3.draw(3, 4.5f)
    val listOfDrow = listOf(drow1, drow2, drow3)
    for (drow in listOfDrow) {
        println(drow)
    }
}

class Screen(val figure: Figure) {
    fun draw(x: Int, y: Float): String {
        return "Нарисован ${figure.name} в координатах ($x, $y)"
    }
}

open class Figure(val name: String) {
    override fun toString(): String = name
}

class Circle(): Figure("Круг")

class Dot: Figure("Точка")

class Square(): Figure("Квадрат")