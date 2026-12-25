fun main() {
    val user = User("User", "12345")
    user.login = "Artem"
    user.password = "123"
    println(user.password)
}

class User(login: String, password: String) {
    var login = login
        set(value) {
            field = value
            println("Логин успешно изменен на $field")
        }
    var password = password
        set(_) {
            println("Вы не можете изменить пароль")
        }
        get() = "*".repeat(field.length)
}