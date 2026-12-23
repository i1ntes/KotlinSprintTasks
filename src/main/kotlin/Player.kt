fun main() {
    val player = Player.create("Artem")
    player.hit(50)
    player.heal(40)
    player.hit(60)
    player.heal(10)
    player.hit(200)
}

class Player private constructor(val name: String, private var hp: Int, private var power: Int) {
    companion object {
        fun create(name: String): Player {
            require(name.isNotBlank()) { "Имя не может быть пустым" }
            return Player(name.trim(), hp = 100, power = 10)
        }
    }
    fun hit(hitPower: Int) {
        if (hitPower > power) {
            val damage = hitPower - power
            hp -= hitPower - power
            println("Вам нанесли $damage урона")
            if (hp <= 0) {
                death()
            }
            println("Сейчас у вас $hp очков здоровья")
        }
    }

    fun heal(healPower: Int) {
        if (hp > 0) {
            hp += healPower
            println("Вы восстановили $healPower здоровья")
            println("Сейчас у вас $hp очков здоровья")
        } else println("Мертвым нельзя хилиться")
    }

    private fun death() {
        hp = 0
        power = 0
        println("Смэрть")
    }
}