fun main() {
    val chat = Chat()
    val artem = chat.createUser("Artem")
    val polina = chat.createUser("Polina")
    val artemMessage = chat.addMessage("Privet, ya Artem", artem)
    chat.addThreadMessage("privet, ya Polina", polina, artemMessage?.id)
    chat.addThreadMessage("kak dela?", artem, artemMessage?.id)
    chat.printChat()
}

class Chat() {
    private val messageList: MutableList<Message> = mutableListOf()
    private var userCount: Int = 0
    private var messageCount: Int = 0

    fun createUser(username: String): User {
        val user = User(0,"anonim")
        if (username.isNotEmpty()) {
            userCount++
            return User(userCount, username)
        } else return user
    }

    fun addMessage(message: String, username: User): Message? {
        if (message.isNotEmpty()) {
            messageCount++
            val msg = Message(messageCount, username, message)
            messageList.add(msg)
            return msg
        } else return null
    }

    fun addThreadMessage(message: String, username: User, parentMessageId: Int?): ChildMessage? {
        val parentId = parentMessageId ?: return null
        for (childMessage in messageList) {
            if (childMessage.id == parentId) {
                messageCount++
                val msg = ChildMessage(messageCount, username, message, parentId)
                messageList.add(msg)
                return msg
            }
        }
        return null
    }

    fun printChat() {
        val grouped = messageList.groupBy {
            msg -> if (msg is ChildMessage) {
            msg.parentMessageId
        } else msg.id
        }
        for ((threadId, messages) in grouped) {
            for (message in messages) {
                if (message is ChildMessage) {
                    println("\t${message.user.username}: ${message.text}")
                } else println("${message.user.username}: ${message.text}")
            }
        }
    }
}

class User(
    val userId: Int,
    val username: String,
)

open class Message(
    val id: Int,
    val user: User,
    val text: String,
)

class ChildMessage(
    id: Int,
    username: User,
    text: String,
    val parentMessageId: Int,
) : Message(id, username, text)