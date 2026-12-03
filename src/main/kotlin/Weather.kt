fun main() {
    val day1 = Weather()
    val day2 = Weather()
    day1.assignment(15, 7, 2)
    day2.assignment(10, -1, 20)
    day1.showWeather()
    day2.showWeather()
}

class Weather {
    var dayTemperature: Int = 0
    var nightTemperature: Int = 0
    var countOfPrecipitation: Int = 0

    fun assignment(dayTemp: Int, nightTemp: Int, precipitation: Int) {
        dayTemperature = dayTemp
        nightTemperature = nightTemp
        countOfPrecipitation = precipitation
    }

    fun showWeather() {
        println("""|Температура днем: $dayTemperature
            |Температура ночью: $nightTemperature
            |Количество осадков: $countOfPrecipitation
        """.trimMargin())
    }
}