package payments

/**
 * Класс Администратор
 */
class Administrator(var name: String) {

    fun blockCardForOverpayment(card: BankCard, attemptedAmount: Double, availableBalance: Double) {
        println("Администратор $name проверяет операцию по карте ${card.maskedNumber}")
        println("Сумма платежа: $attemptedAmount руб., Доступно: $availableBalance руб.")

        if (attemptedAmount > availableBalance) {
            card.block()
            println("Причина: превышение доступного лимита (попытка списания $attemptedAmount руб.)")
        } else {
            println("Превышения не обнаружено")
        }
    }

    fun showAllClients(clientList: List<Client>) {
        println("Администратор $name просматривает список клиентов:")
        for (client in clientList) {
            println("- ${client.name}")
        }
    }
}