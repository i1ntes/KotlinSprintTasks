fun main() {
    val parcel = Package(1, "Moscow")
    parcel.location = "St. Petersburg"
    parcel.location = "Vladimir"
    println(parcel.moveCount)
}

class Package(val individualNumber: Int, location: String) {
    var moveCount = 0
    var location = location
        set(value) {
            moveCount++
            field = value
        }
}