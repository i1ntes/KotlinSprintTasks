fun main() {
    val temperature = Temperature(32)
    val precipitation = PrecipitationAmount(22)
    val server1 = WeatherServer(temperature)
    val server2 = WeatherServer(precipitation)
    server1.showInfo()
    server2.showInfo()

}

abstract class WeatherStationStats(val data: Int)

class Temperature(data: Int) : WeatherStationStats(data) {

}

class PrecipitationAmount(data: Int) : WeatherStationStats(data) {

}

class WeatherServer(val weatherData: WeatherStationStats) {
    fun showInfo() {
        if (weatherData is PrecipitationAmount) {
            println("Количество осадков: ${weatherData.data} мм")
        } else if (weatherData is Temperature) {
            println("Температура: ${weatherData.data} градуса")
        }
    }
}