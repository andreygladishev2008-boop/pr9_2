import payments.*

// Псевдонимы (исправлено - теперь все используются)
typealias Cl = Client
typealias Acc = Account
typealias Card = BankCard
typealias Ord = Order
typealias Adm = Administrator

fun main() {
    println("СИСТЕМА ПЛАТЕЖЕЙ\n")

    // Создаем администратора (используем тип Adm)
    val admin: Adm = Administrator("Петров А.И.")

    // Создаем клиентов (используем тип Cl)
    println("\n=== КЛИЕНТ 1 ===")
    val client1: Cl = Client("Иванов И.И.")
    client1.createAccount(1000.0, "40817810099910004321")
    client1.createCard("4276 3800 1234 5678", "12/25", "123")

    // Используем Acc для демонстрации
    val account1: Acc? = client1.account
    account1?.show()

    // Используем Card для демонстрации
    val card1: Card? = client1.card
    card1?.show()

    // Клиент 1 оплачивает заказ (используем Ord)
    val order1: Ord = client1.createOrder("Товары для дома", 500.0)
    order1.show()

    val payment1 = client1.payOrder(order1)
    payment1?.show()

    // Клиент 1 делает перевод другому клиенту
    println("\n=== КЛИЕНТ 2 ===")
    val client2: Cl = Client("Петрова Н.С.")
    client2.createAccount(500.0, "40817810099910004322")
    client2.createCard("4276 3800 8765 4321", "10/26", "456")

    val account2: Acc? = client2.account
    account2?.show()

    val card2: Card? = client2.card
    card2?.show()

    // Перевод между счетами - ИСПРАВЛЕНО: используем локальные переменные вместо прямого доступа к свойствам
    val acc1 = client1.account
    val acc2 = client2.account

    if (acc1 != null && acc2 != null) {
        val transferPayment = client1.transferToAccount(acc1, acc2, 200.0)
        transferPayment?.show()
    } else {
        println("Перевод невозможен: один из счетов не существует")
    }

    // Демонстрация превышения платежа
    println("\n=== ПРЕВЫШЕНИЕ ПЛАТЕЖА ===")
    val largeOrder = client1.createOrder("Дорогая покупка", 1000.0)
    val largePayment = client1.payOrder(largeOrder)

    if (largePayment == null) {
        println("Платеж отклонен: недостаточно средств")
    }

    // Администратор блокирует карту за превышение - ИСПРАВЛЕНО: используем локальную переменную
    val cardForCheck = client1.card
    val accountForCheck = client1.account

    if (cardForCheck != null && largePayment == null) {
        admin.blockCardForOverpayment(cardForCheck, 1000.0, accountForCheck?.balance ?: 0.0)
    }

    // Клиент блокирует карту
    println("\n=== БЛОКИРОВКА КАРТЫ КЛИЕНТОМ ===")
    client1.blockCard()

    // Клиент аннулирует счет
    println("\n=== АННУЛИРОВАНИЕ СЧЕТА ===")
    client1.closeAccount()
}