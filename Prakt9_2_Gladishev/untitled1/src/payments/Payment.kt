package payments

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Класс Платеж
 */
class Payment(var order: Order?, var client: Client, var account: Account, var card: BankCard, var amount: Double) {
    val dateTime: LocalDateTime = LocalDateTime.now()
    val paymentId: String = "PAY-${System.currentTimeMillis().toString().takeLast(8)}"

    fun show() {
        println("ПЛАТЕЖ №$paymentId")
        println("Дата: ${dateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))}")
        println("Клиент: ${client.name}")
        println("Счет списания: ${account.number}")
        println("Карта: ${card.maskedNumber}")

        if (order != null) {
            println("Заказ: ${order!!.description}")
            order!!.isPaid = true
        } else {
            println("Назначение: Перевод между счетами")
        }

        println("Сумма: $amount руб.")
        println("Статус: ВЫПОЛНЕН")
        println("-------------------")
    }
}