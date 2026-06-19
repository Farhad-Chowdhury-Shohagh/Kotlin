class BankAccount(private val accountHolder: String, private var balance: Double) {
    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposited: $amount")
        } else {
            println("Invalid deposit amount.")
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Invalid withdrawal amount.")
        } else if (amount > balance) {
            println("Insufficient balance.")
        } else {
            balance -= amount
            println("Withdrawn: $amount")
        }
    }

    fun displayAccount() {
        println("Account Holder: $accountHolder")
        println("Current Balance: $balance")
    }
}

fun main() {
    println("===== Bank Account System =====")
    val account = BankAccount("Farhad", 1000.0)

    while (true) {
        println("\n1. Deposit")
        println("2. Withdraw")
        println("3. Display Account")
        println("4. Exit")
        print("Choose an option: ")

        when (readLine()) {
            "1" -> {
                print("Enter deposit amount: ")
                val amount = readLine()?.toDoubleOrNull() ?: 0.0
                account.deposit(amount)
            }
            "2" -> {
                print("Enter withdrawal amount: ")
                val amount = readLine()?.toDoubleOrNull() ?: 0.0
                account.withdraw(amount)
            }
            "3" -> account.displayAccount()
            "4" -> return
            else -> println("Invalid option.")
        }
    }
}
