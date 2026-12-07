fun main() {
    val contact = NewContact("Ростислав", 89123456789, "Reddit")
    contact.printContact()
}

class NewContact(
    val name: String,
    val phoneNumber: Long,
    val companyName: String? = null,
) {
    fun printContact() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${companyName ?: "<не указано>"}")
    }
}