fun main() {
    val tank = Tank("T-34")
    tank.shooting()

    tank.takeBullets(Bullet.BLUE)
    tank.shooting()

    tank.takeBullets(Bullet.GREEN)
    tank.shooting()

    tank.takeBullets(Bullet.RED)
    tank.shooting()
}

enum class Bullet(val color: String, val damage: Int) {
    BLUE("Синие", 5),
    GREEN("Зеленые", 10),
    RED("Красные", 20);

    fun showColorInfo() = color
    fun showDamageInfo() = damage
}

class Tank(val name: String) {
    private var currentBullet: Bullet? = null


    fun takeBullets(bullets: Bullet) {
        currentBullet = bullets
        println("$name взял патроны: ${bullets.showColorInfo()} (урон ${bullets.showDamageInfo()})")
    }

    fun shooting() {
        val bullet = currentBullet
        if (bullet == null) {
            println("$name не заряжен")
            return
        }
        println("$name выстрелил и нанёс ${bullet.showDamageInfo()} урона")
    }
}