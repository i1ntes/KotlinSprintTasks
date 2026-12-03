fun main() {
    val day1 = Weather()
    val day2 = Weather()
    day1.assignmentAndShow(15, 7, false)
    day2.assignmentAndShow(10, -1, true)

}

class Weather {
    var dayTemperature: Int = 0
    var nightTemperature: Int = 0
    var wasPrecipitation: Boolean = false
    fun assignmentAndShow(dayTemp: Int, nightTemp: Int, precipitation: Boolean) {
        dayTemperature = dayTemp
        nightTemperature = nightTemp
        wasPrecipitation = precipitation
        println(
            """|Температура днем: $dayTemperature
            |Температура ночью: $nightTemperature""".trimMargin()
        )
        if (wasPrecipitation) {
            println("Осадки были: Да")
        } else println("Осадки были: Нет")
    }
}