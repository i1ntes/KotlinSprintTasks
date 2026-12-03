fun main() {
    val day1 = WeatherValidator(15, 3, false)
    val day2 = WeatherValidator(2, -5, true)
    day1.showWeather()
    day2.showWeather()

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