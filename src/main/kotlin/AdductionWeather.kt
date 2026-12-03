fun main() {
    val day1 = AdductionWeather(322, 222, false)
    day1.showWeather()
}

class AdductionWeather(
    dayKelvinTemperature: Int,
    nightKelvinTemperature: Int,
    wasPrecipitation: Boolean,
) {
    var dayCelsiusTemperature = dayKelvinTemperature - 273
    var nightCelsiusTemperature1 = nightKelvinTemperature - 273
    val wasPrecipitation = wasPrecipitation

    fun showWeather() {
        println(
            """|Температура днем: $dayCelsiusTemperature
            |Температура ночью: $nightCelsiusTemperature1""".trimMargin()
        )
        if (wasPrecipitation) {
            println("Осадки были: Да")
        } else println("Осадки были: Нет")
    }
}