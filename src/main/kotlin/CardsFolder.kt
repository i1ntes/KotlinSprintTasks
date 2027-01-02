fun main() {
    fun parseSex(input: String): Sex {
        val normalized = input.lowercase()
        return when (normalized) {
            "мужской" -> Sex.MALE
            "женский" -> Sex.FEMALE
            else -> Sex.OTHER
        }
    }

    fun create() {
        var userName = ""
        var userSex = Sex.OTHER
        while (userName.isBlank()) {
            println("Ваше имя?")
            userName = readln().trim()
            if (userName.isBlank()) println("Имя обязательно")
            if (userName.isNotBlank()) continue
        }

        while (userSex == Sex.OTHER) {
            println("Ваш пол?")
            val userSexInput = readln().trim()
            userSex = parseSex(userSexInput)
            if (userSex == Sex.OTHER) {
                println("Неверно. Пол можно указать в формате (${Sex.MALE.displayedName}/${Sex.FEMALE.displayedName})")
            }
        }
        Person.createPerson(userName, userSex)
    }

    while(Person.personsCount < 5) {
    println("Укажите имя и пол")
    println("Пол можно указать в формате (${Sex.MALE.displayedName}/${Sex.FEMALE.displayedName})")
    create()
    }
}

enum class Sex(val displayedName: String) {
    MALE("Мужской"),
    FEMALE("Женский"),
    OTHER("Другой")
}

class Person private constructor(val name: String, val sex: Sex) {
    override fun toString(): String = "Имя: $name, Пол: ${sex.displayedName}"
    companion object {
        private val listOfPersons = mutableListOf<Person>()
        val personsCount = listOfPersons.size
        fun createPerson(name: String, sex: Sex) {
            val person = Person(name, sex)
            listOfPersons.add(person)
            if (listOfPersons.size == 5) {
                println(listOfPersons.joinToString("\n"))
            }
        }
    }
}