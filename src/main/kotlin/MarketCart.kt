fun main() {
    val order = Order(12345)
    order.setNewStatus("Скорее, пожалуйста")
}

class Order(number: Int) {
    private val orderNumber = number
    private var status = "Заказ в обработке"

    private fun changeStatus(newStatus: String) {
        status = newStatus
    }

    fun setNewStatus(newStatus: String) {
        println("Напишите номер вашего заказа")
        val userOrderNumber = readln().toInt()
        if (userOrderNumber == orderNumber) {
            changeStatus(newStatus)
            println("Статус заказа изменен на: $status")
        } else {
            print("Неверный номер заказа")
        }
    }
}