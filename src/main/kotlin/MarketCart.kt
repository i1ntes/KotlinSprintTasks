fun main() {
    val order = Order(12345)
    order.getNewStatus("Скорее, пожалуйста")
}

class Order(number: Int) {
    private val orderNumber = number
    private var status = "Заказ в обработке"

    private fun changeStatus(isValid: Boolean, newStatus: String) {
        if (isValid) status = newStatus
    }

    fun getNewStatus(newStatus: String){
        println("Напишите номер вашего заказа")
        val userOrderNumber = readln().toInt()
        if (userOrderNumber == orderNumber) {
            changeStatus(true, newStatus)
            status = newStatus
            println("Статус заказа изменен на: $status")
        } else {
            print("Неверный номер заказа")
        }
    }
}