fun main() {
    val forum = Forum()
    val user1 = SimpleUser("Artem")
    val user2 = SimpleUser("Igor")
    val admin = Admin("Zina")

    forum.addUser(user1)
    forum.addUser(user2)
    forum.addUser(admin)

    val msg1 = user1.writeMessage(forum, "Privet")
    val msg2 = admin.writeMessage(forum, "Privet-privet")
    val msg3 = user2.writeMessage(forum, "Privet rebyata")

    user1.readMessage(msg3)
    admin.deleteMessage(forum, msg1)
    admin.deleteUser(forum, user1)
}

abstract class User(val name: String) {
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
        val removed = forum.removeUser(user)
        if (removed) {
            println("Админ - $name, забанил пользователя ${user.name}")
        }
    }

    fun deleteMessage(forum: Forum, message: Message) {
        val removed = forum.removeMessage(message)
        if (removed) {
            println("Админ - $name, удалил сообщение от ${message.authorName}: ${message.text}")
        }
    }
}

class SimpleUser(name: String) : User(name)

class Admin(name: String) : User(name), AdminRights

class Message(val authorName: String, val text: String)

class Forum {
    private val users = mutableListOf<User>()
    private val messages = mutableListOf<Message>()

    fun addUser(user: User) {
        users.add(user)
    }

    fun removeUser(user: User): Boolean {
        return users.remove(user)
    }

    fun addMessage(message: Message) {
        messages.add(message)
    }

    fun removeMessage(message: Message): Boolean {
        return messages.remove(message)
    }
}