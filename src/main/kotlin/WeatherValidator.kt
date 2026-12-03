fun main() {
    val day1 = WeatherValidator(15, 3, false)
    day1.showWeather()
}

class WeatherValidator(
    val dayTemperature: Int,
    val nightTemperature: Int,
    val wasPrecipitation: Boolean,
) {
    fun showWeather() {
        println(
            """|Температура днем: $dayTemperature
            |Температура ночью: $nightTemperature""".trimMargin()
        )
        if (wasPrecipitation) {
            println("Осадки были: Да")
        } else println("Осадки были: Нет")
    }
}