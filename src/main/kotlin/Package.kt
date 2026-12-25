fun main() {
    val parcel = Package(1, "Moscow")
    parcel.location = "St. Petersburg"
    parcel.location = "Vladimir"
    println(parcel.moveCount)
}

class Package(val individualNumber: Int, location: String) {
    private var _moveCount = 0
    val moveCount: Int get() = _moveCount
    var location = location
        set(value) {
            _moveCount++
            field = value
        }
}