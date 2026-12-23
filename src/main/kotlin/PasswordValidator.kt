fun main() {
    val user = User()
    user.createUser()
    val validation = user.validatePassword("12345")
    user.showInfoAboutValidation(validation)
}

open class User(
    private var username: String = "",
    private var password: String = "",
    ) {
    fun createUser() {
        println("Придумайте логин")
        username = readln()
        println("Придумайте пароль")
        password = readln()
    }

    internal fun validatePassword(pass: String): Boolean {
        var passwordIsValid = false
        if (password == pass) {
            passwordIsValid = true
        }
        return passwordIsValid
    }

    fun showInfoAboutValidation (isValid: Boolean) {
        if (isValid) println("Пароль подошел")
        else println("Неверный пароль")
    }
}