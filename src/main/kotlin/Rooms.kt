fun main() {
    val user1 = User("Артем")
    val user2 = User(name = "Денис")

    val room = Room(name = "Комната",
        cover = 1,
        )
    room.addUser(user1)
    room.addUser(user2)
    room.updateUserStatusInRoom(userName = "Артем", newStatus = "Новый статус")
}

class Room(
    val name: String,
    var cover: Int,
    var activeUsers: MutableList<User> = mutableListOf(),
) {
    fun addUser(user: User) {
        activeUsers.add(user)
    }

    fun updateUserStatusInRoom(userName: String, newStatus: String) {
        for (user in activeUsers) {
            if (user.name == userName) {
                println("Ваш статус: ${user.status}")
                user.status = newStatus
                println("Статус изменен на ${user.status}")
            }
        }
    }
}

class User(
    val name: String,
    var status: String = "микрофон выключен",
)