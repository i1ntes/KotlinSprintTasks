fun main() {
    val satellite1 = Satellite(true, true, "Moon")
    val satellite2 = Satellite(false, true, "Ares")
    val nebula = Planet(true, true, "Nebula", mutableListOf(satellite1, satellite2))
    nebula.showInfo()
}

open class CosmicBody(val hasAnAtmosphere: Boolean, val suitableForLanding: Boolean)

class Satellite(
    hasAnAtmosphere: Boolean,
    suitableForLanding: Boolean,
    val name: String
) : CosmicBody(hasAnAtmosphere, suitableForLanding)

class Planet(
    hasAnAtmosphere: Boolean,
    suitableForLanding: Boolean,
    val name: String,
    val satellites: MutableList<Satellite> = mutableListOf<Satellite>(),
) : CosmicBody(hasAnAtmosphere, suitableForLanding) {
    fun showInfo() {
        println("Название планеты: $name")
        if (satellites.isNotEmpty()) {
            val satelliteNamesList = mutableListOf<String>()
            for (satellite in satellites) {
                satelliteNamesList.add(satellite.name)
            }
            println("Название спутников: ${satelliteNamesList.joinToString()}")
        }
    }
}