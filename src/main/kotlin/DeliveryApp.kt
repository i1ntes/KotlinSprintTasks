fun main() {
    val rectangularParcel = RectangularParcel(2, 4, 6)
    val cubeParcel = CubeParcel(6)
    val area1 = rectangularParcel.calculateArea(rectangularParcel)
    val area2 = cubeParcel.calculateArea(cubeParcel)

    println(area1)
    println(area2)
}

open class Parcel() {
    fun calculateArea(parcel: Parcel): Int {
        return when (parcel) {
            is CubeParcel -> 6 * parcel.length * parcel.length
            is RectangularParcel -> 2 * (parcel.width * parcel.length+parcel.length * parcel.height+parcel.width * parcel.height)
            else -> 0
        }
    }
}

class RectangularParcel(val length: Int, val width: Int, val height: Int): Parcel()

class CubeParcel(val length: Int): Parcel()
