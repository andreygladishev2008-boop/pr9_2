package payments

/**
 * Класс Клиент
 */
class Client(var name: String) {
    var account: Account? = null
    var card: BankCard? = null

    fun createAccount(initialBalance: Double, accountNumber: String): Account {
        account = Account(accountNumber, initialBalance, this)
        println("$name открыл счет №${account?.number} с балансом $initialBalance руб.")
        return account!!
    }

    fun createCard(cardNumber: String, expiryDate: String, cvv: String): BankCard {
        card = BankCard(cardNumber, expiryDate, cvv, this)
        println("$name оформил карту ${card?.maskedNumber}")
        return card!!
    }

    fun createOrder(description: String, amount: Double): Order {
        println("$name создает заказ: $description на сумму $amount руб.")
        return Order(description, amount, this)
    }

    fun payOrder(order: Order): Payment? {
        println("$name пытается оплатить заказ '${order.description}'")

        return if (account != null && card != null && !card!!.isBlocked) {
            if (account!!.balance >= order.amount) {
                account!!.balance -= order.amount
                val payment = Payment(order, this, account!!, card!!, order.amount)
                println("Оплата прошла успешно")
                payment
            } else {
                println("Ошибка: недостаточно средств на счете")
                null
            }
        } else {
            println("Ошибка: отсутствует счет, карта или карта заблокирована")
            null
        }
    }

    fun transferToAccount(fromAccount: Account, toAccount: Account, amount: Double): Payment? {
        println("$name переводит $amount руб. со счета ${fromAccount.number} на счет ${toAccount.number}")

        return if (card != null && !card!!.isBlocked && fromAccount.balance >= amount) {
            fromAccount.balance -= amount
            toAccount.balance += amount
            val payment = Payment(null, this, fromAccount, card!!, amount)
            println("Перевод выполнен успешно")
            payment
        } else {
            println("Ошибка: недостаточно средств или карта заблокирована")
            null
        }
    }

    fun blockCard() {
        if (card != null) {
            card!!.isBlocked = true
            println("$name заблокировал карту ${card!!.maskedNumber}")
        } else {
            println("У $name нет карты для блокировки")
        }
    }

    fun closeAccount() {
        if (account != null) {
            println("$name аннулирует счет №${account!!.number} с остатком ${account!!.balance} руб.")
            account = null
            card = null // При закрытии счета карта тоже аннулируется
            println("Счет успешно аннулирован")
        } else {
            println("У $name нет счета для аннулирования")
        }
    }
}