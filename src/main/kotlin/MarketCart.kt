fun main() {
    val order = Order(12345)
    order.getNewStatus()
}

class Order(number: Int) {
    var orderNumber = number
    private set
    private var orderIsReady = false
    private var status = "Заказ в обработке"

    private fun changeStatus(isValid: Boolean) {
        if (isValid) {
            orderIsReady = true
            status = "Заказ принят"
        }
    }

    fun getNewStatus() {
        println("Напишите номер вашего заказа")
        val userOrderNumber = readln().toInt()
        if (userOrderNumber == orderNumber) {
            changeStatus(true)
            println(status)
        } else {
            print("Неверный номер заказа")
        }
    }
}