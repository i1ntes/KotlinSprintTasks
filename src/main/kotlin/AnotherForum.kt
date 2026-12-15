fun main() {
    val forum = Forum()
    val user1 = SimpleUser("Artem")
    val user2 = SimpleUser("Igor")
    val admin = Admin("Zina")

    forum.users.add(user1)
    forum.users.add(user2)
    forum.users.add(admin)

    val msg1 = user1.writeMessage(forum, "Privet")
    val msg2 = admin.writeMessage(forum, "Privet-privet")
    val msg3 = user2.writeMessage(forum, "Privet rebyata")

    user1.readMessage(msg3)
    admin.deleteMessage(forum, msg1)
    admin.deleteUser(forum, user1)
}

abstract class User(val name: String)

interface SimpleUserRights {
    val name: String

    fun readMessage(message: Message) {
        println("$name читает сообщение от ${message.authorName}: ${message.text}")
    }

    fun writeMessage(forum: Forum, text: String): Message {
        val message = Message(name, text)
        forum.addMessage(message)
        println("$name написал: $text")
        return message
    }
}

interface AdminRights {
    val name: String

    fun deleteUser(forum: Forum, user: User) {
        val removed = forum.users.remove(user)
        if (removed) {
            println("Админ - $name, забанил пользователя ${user.name}")
        }
    }

    fun deleteMessage(forum: Forum, message: Message) {
        val removed = forum.messages.remove(message)
        if (removed) {
            println("Админ - $name, удалил сообщение от ${message.authorName}: ${message.text}")
        }
    }
}

class SimpleUser(name: String) : User(name), SimpleUserRights

class Admin(name: String) : User(name), SimpleUserRights, AdminRights

class Message(val authorName: String, val text: String)

class Forum {
    val users = mutableListOf<User>()
    val messages = mutableListOf<Message>()

    fun addMessage(message: Message) {
        messages.add(message)
    }
}