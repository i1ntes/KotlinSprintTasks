fun main() {
    val fishes = Fish.entries
    println("Вы можете добавить в аквариум таких рыб: $fishes")
}

enum class Fish {
    GUPPY,
    ANGELFISH,
    GOLDFISH,
    SIAMESE_FIGHTING_FISH
}