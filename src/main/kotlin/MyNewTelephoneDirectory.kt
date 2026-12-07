fun main() {
    val listOfContacts = mutableListOf<ContactNewCopy>()
    fun addNewContact() {
        println("Введите имя")
        val name = readln()
        println("Введите номер телефона")
        val number = readln().toLongOrNull()
        if (number == null) {
            println("Вы не ввели номер телефона")
        }
        println("Введите название компании")
        var companyName: String? = readln()
        if (companyName.isNullOrEmpty()) {
            companyName = null
        }
        if (number != null) {
            val newContact = ContactNewCopy(name, number, companyName)
            listOfContacts.add(newContact)
        }
    }
    addNewContact()
    addNewContact()
    addNewContact()
    for (contact in listOfContacts) {
        contact.printContact()
    }
}

class ContactNewCopy(
    val name: String? = "Аноним",
    val phoneNumber: Long,
    val companyName: String? = null,
) {
    fun printContact() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${companyName ?: "<не указано>"}")
    }
}