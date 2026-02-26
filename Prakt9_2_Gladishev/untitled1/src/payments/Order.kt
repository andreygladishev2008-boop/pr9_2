package payments

/**
 * Класс Заказ
 */
class Order(var description: String, var amount: Double, var client: Client) {
    var isPaid: Boolean = false

    fun show() {
        println("ЗАКАЗ")
        println("Описание: $description")
        println("Сумма: $amount руб.")
        println("Клиент: ${client.name}")
        println("Статус: ${if (isPaid) "ОПЛАЧЕН" else "ОЖИДАЕТ ОПЛАТЫ"}")
        println("-------------------")
    }
}