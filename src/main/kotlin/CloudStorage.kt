fun main() {
    val storage = CloudStorage(true)
    println(storage.name)
    println(storage.numberOfFiles)
}

class CloudStorage(private val secret: Boolean) {
    val name = "CloudStorage"
        get() {
            if (secret) {
                return "скрытая папка"
            } else return field
        }

    val numberOfFiles = 15
        get() {
            if (secret) {
                return 0
            } else return field
        }
}