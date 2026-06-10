class Client(
    id: String, name: String, email: String,
    val registrationDate: String
) : User(id, name, email) {
    val contracts = mutableListOf<InsuranceContract>()

    fun viewContracts() {
        println(" Договоры клиента $name (${contracts.size} шт.):")
        contracts.forEach { println("  📄 ${it.id} | Статус: ${it.getState()}") }
    }

    fun registerClaim(contract: InsuranceContract, amount: Double): Claim {
        println(" Клиент $name регистрирует случай на $amount для договора ${contract.id}")
        return Claim("CL-${System.currentTimeMillis()}", contract, amount)
    }
}