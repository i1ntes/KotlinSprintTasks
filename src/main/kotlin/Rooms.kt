fun main() {

}

class Room(
    val name: String,
    var cover: Int,
    var activeUsers: MutableList<String> = mutableListOf(),
    var userStatus: String = "микрофон выключен"
) {
    fun addUser(user: User) {
        activeUsers.add(user.name)
    }

    fun updateUserStatusInRoom(user: String, oldStatus: String, newStatus: String) {
        if (activeUsers.contains(user)) {
        } else {
            println("Пользователь не найден")
            return
        }
    }
}

class User(
    val name: String,
    var status: String = "микрофон выключен",
) {
    fun updateStatus(): String {
        println("Ваш статус: $status")
        println("Введите новый статус")
        val newStatus = readln()
        return newStatus
    }
}