fun main() {
    val screen = Screen()
    val circle = Circle()
    val dot = Dot()
    val square = Square()
    val drow1 =screen.draw(circle, 1, 2)
    val drow2 = screen.draw(dot, 1.3f, 4.6f)
    val drow3 = screen.draw(square, 27, 38)
    val listOfDrow = listOf(drow1, drow2, drow3)
    for (drow in listOfDrow) {
        println(drow)
    }
}

class Screen {
    fun draw(figure: Figure, x: Int, y: Int): String {
        return "Фигура $figure нарисована в координатах ($x, $y)"
    }

    fun draw(figure: Figure, x: Float, y: Float): String {
        return "Фигура $figure нарисована в координатах ($x, $y)"
    }
}

open class Figure(val name: String) {
    override fun toString(): String = name
}

class Circle: Figure("Круг")

class Dot: Figure("Точка")

class Square: Figure("Квадрат")