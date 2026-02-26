package payments

/**
 * Класс Счет
 */
class Account(var number: String, var balance: Double, var owner: Client) {

    fun show() {
        println("СЧЕТ №$number")
        println("Владелец: ${owner.name}")
        println("Баланс: $balance руб.")
        println("-------------------")
    }
}