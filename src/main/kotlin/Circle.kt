fun main() {
    val circle = Circle(28.2)
    val circumference = circle.getCircumference()
    val area = circle.getArea()
    println("Длина окружности = $circumference")
    println("Площадь окружности = $area")
}

class Circle(private val radius: Double) {
    private val pi = 3.14

    fun getCircumference(): Double {
        return 2 * pi * radius
    }

    fun getArea(): Double {
        return pi * radius * radius
    }
}