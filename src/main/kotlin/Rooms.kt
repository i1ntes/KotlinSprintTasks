fun main() {
    val user1 = User("Артем")
    val user2 = User(name = "Денис")

    val room = Room(name = "Комната",
        cover = 1,
        )
    room.addUser(user1)
    room.addUser(user2)
    room.updateUserStatusInRoom(userName = "Артем", newStatus = "разговаривает")
}

class Room(
    val name: String,
    var cover: Int,
    val activeUsers: MutableList<User> = mutableListOf(),
) {
    fun addUser(user: User) {
        activeUsers.add(user)
    }

    fun updateUserStatusInRoom(userName: String, newStatus: String) {
        for (user in activeUsers) {
            if (user.name == userName) {
                when (newStatus) {
                    "пользователь заглушен" -> user.status = newStatus
                    "разговаривает" -> user.status = newStatus
                    "микрофон выключен" -> user.status = newStatus
                    else -> println("Введите корректный статус")
                }
            }
        }
    }
}

class User(
    val name: String,
    var status: String = "микрофон выключен",
    val cover: Int = 1,
)