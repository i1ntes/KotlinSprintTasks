import kotlin.random.Random

fun main() {
    val listOfWeatherData = mutableListOf<AverageWeather>()
    for (day in 1..30) {
        listOfWeatherData.add(
            AverageWeather(
                Random.nextInt(-30, 40),
                Random.nextInt(-30, 40),
                Random.nextBoolean()
            )
        )
    }
    val dayWeather = listOfWeatherData.map {
        it.dayTemperature
    }
    val nightWeather = listOfWeatherData.map {
        it.nightTemperature
    }

    fun rainyDaysCounter(listOfDays: MutableList<AverageWeather>): Int {
        var rainyDays = 0
        for (day in listOfDays) {
            if (day.wasPrecipitation) rainyDays++
        }
        return rainyDays
    }

    val averageDayWeather = dayWeather.average().toFloat()
    val averageNightWeather = nightWeather.average().toFloat()
    val rainyDays = rainyDaysCounter(listOfWeatherData)

    println(
        """|Средняя дневная температура за 30 дней: $averageDayWeather 
        |Средняя ночная температура за 30 дней: $averageNightWeather
        |Дней с осадками: $rainyDays
    """.trimMargin()
    )
}

class AverageWeather(
    val dayTemperature: Int,
    val nightTemperature: Int,
    val wasPrecipitation: Boolean,
)
