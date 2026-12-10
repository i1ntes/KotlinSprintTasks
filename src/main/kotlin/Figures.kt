fun main() {
    val circle1 = Circle("Black", 45)
    val circle2 = Circle("White", 86)
    val rectangle1 = Rectangle("Black", 50, 30)
    val rectangle2 = Rectangle("White", 25, 75)
    val figuresList = listOf(circle1, circle2, rectangle1, rectangle2)

    fun sumOfBlackFiguresPerimeter(){
        var sumOfPerimeter = 0.0
        for (figure in figuresList){
            if (figure.color == "Black"){
                sumOfPerimeter += figure.perimeterCalculation()
            }
        }
        println(sumOfPerimeter)
    }

    fun sumOfWhiteFiguresArea(){
        var sumOfArea = 0.0
        for (figure in figuresList){
            if (figure.color == "White"){
                sumOfArea += figure.areaCalculation()
            }
        }
        println(sumOfArea)
    }
    sumOfBlackFiguresPerimeter()
    sumOfWhiteFiguresArea()
}

abstract class Figure (val color: String,) {
    abstract fun areaCalculation(): Double
    abstract fun perimeterCalculation(): Double
}

class Circle (color: String, val radius: Int) : Figure(color) {
    override fun areaCalculation(): Double {
        return Math.PI * radius * radius
    }
    override fun perimeterCalculation(): Double {
        return Math.PI * 2 * radius
    }
}

class Rectangle (color: String, val height: Int, val width: Int) : Figure(color) {
    override fun areaCalculation(): Double {
        return (width * height).toDouble()
    }
    override fun perimeterCalculation(): Double{
        return ((width + height) * 2).toDouble()
    }
}