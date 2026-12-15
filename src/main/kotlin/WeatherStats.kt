fun main() {
    val temperature = Temperature(32)
    val precipitation = PrecipitationAmount(22)
    val server = WeatherServer()
    server.showInfo(temperature)
    server.showInfo(precipitation)

}

abstract class WeatherStationStats(val data: Int)

class Temperature(data: Int) : WeatherStationStats(data)

class PrecipitationAmount(data: Int) : WeatherStationStats(data)

class WeatherServer() {
    fun showInfo(weatherData: WeatherStationStats) {
        if (weatherData is PrecipitationAmount) {
            println("Количество осадков: ${weatherData.data} мм")
        } else if (weatherData is Temperature) {
            println("Температура: ${weatherData.data} градуса")
        }
    }
}