enum class ClaimState { REGISTERED, APPROVED, REJECTED }

class Claim(val id: String, val contract: InsuranceContract, var amount: Double) {
    private var state = ClaimState.REGISTERED

    fun approve() {
        require(contract.getState() == ContractState.ACTIVE) { " Выплата невозможна: договор не активен" }
        state = ClaimState.APPROVED
        println(" [Claim] Случай $id одобрен. Выплата: $amount")
    }

    fun reject() {
        state = ClaimState.REJECTED
        println(" [Claim] Случай $id отклонён менеджером")
    }

    fun getState() = state
}