package payments

/**
 * Класс Банковская карта
 */
class BankCard(var number: String, var expiryDate: String, var cvv: String, var owner: Client) {
    var isBlocked: Boolean = false
    val maskedNumber: String
        get() = "**** **** **** ${number.takeLast(4)}"

    fun show() {
        println("БАНКОВСКАЯ КАРТА")
        println("Номер: $maskedNumber")
        println("Срок действия: $expiryDate")
        println("Владелец: ${owner.name}")
        println("Статус: ${if (isBlocked) "ЗАБЛОКИРОВАНА" else "АКТИВНА"}")
        println("-------------------")
    }

    fun block() {
        isBlocked = true
        println("Карта $maskedNumber заблокирована")
    }
}