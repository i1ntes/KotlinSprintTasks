fun main() {
    fun addNewContact() {
        println("Введите имя")
        val name = readln()
        println("Введите номер телефона")
        val number: Long = try {
            readln().toLong()
        } catch (e: NumberFormatException) {
            println("Ошибка: Вы ввели не число")
            return
        }
        println("Введите название компании")
        var companyName: String? = readln()
        if (companyName.isNullOrEmpty()) {
            companyName = null
        }
        val newContact = UserContact(name, number, companyName)
        newContact.printContact()
    }
    addNewContact()
}

class UserContact(
    val name: String? = "Аноним",
    val phoneNumber: Long,
    val companyName: String? = null,
) {
    fun printContact() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${companyName ?: "<не указано>"}")
    }
}