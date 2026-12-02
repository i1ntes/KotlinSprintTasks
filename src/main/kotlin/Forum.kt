fun main() {
    val forum = Forum()
    forum.createNewUser("Артём")
    forum.createNewUser("Никита")
    forum.createNewMessage(1, "Привет, Никита")
    forum.createNewMessage(2, "Привет, Артём")
    forum.printThread()
}

class Forum() {
    val usersList: MutableList<ForumUser> = mutableListOf()
    val userMessages: MutableList<ForumMessage> = mutableListOf()
    var userId: Int = 1
    fun createNewUser(userName: String): ForumUser {
        val member = ForumUser.Builder().build(id = userId++, name = userName)
        usersList.add(member)
        return member
    }

    fun createNewMessage(authorId: Int, messageText: String): ForumMessage? {
        var isUser = false
        for (user in usersList) {
            if (user.userId == authorId) {
                isUser = true
                break
            }
        }
        if (!isUser) {
            return null
        }
        val message = ForumMessage.Builder().build(authorId, messageText)
        userMessages.add(message)
        return message
    }

    fun printThread() {
        val thread = mutableListOf<String>()
        for (msg in userMessages) {
            var authorName = ""
            for (user in usersList) {
                if (user.userId == msg.authorId) {
                    authorName = user.userName
                    break
                }
            }
            thread.add("$authorName: ${msg.message}")
        }
        println(thread.joinToString("\n"))
    }
}

class ForumUser private constructor(
    val userId: Int,
    val userName: String,
) {
    class Builder() {
        var userId = 0
        var userName = ""
        fun build(id: Int, name: String): ForumUser {
            userId = id
            userName = name
            return ForumUser(userId, userName)
        }
    }
}

class ForumMessage private constructor(
    val authorId: Int,
    val message: String,
) {
    class Builder() {
        var authorId = 0
        var message = ""
        fun build(id: Int, userMessage: String): ForumMessage {
            authorId = id
            message = userMessage
            return ForumMessage(authorId, message)
        }
    }
}