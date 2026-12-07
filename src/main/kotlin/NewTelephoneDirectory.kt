fun main() {
    val listOfContacts = listOf(
        ContactCopy("Igor", 83984948398,),
        ContactCopy("Svyat", 678678698909,),
        ContactCopy("Olga", 4837897899, "null"),
        ContactCopy("Patrick", 678678698909, "CP Company"),
        ContactCopy("Name", 7896785675, "New Balance"))
    for (contact in listOfContacts) {
        if (contact.companyName != null) {
            println(contact.companyName)
        }
    }
}

class ContactCopy(
    val name: String,
    val phoneNumber: Long,
    val companyName: String? = null,
) {
    fun printContact() {
        println("Имя: $name\nНомер: $phoneNumber\nКомпания: ${companyName ?: "<не указано>"}")
    }
}