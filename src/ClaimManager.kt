class ClaimManager(
    id: String, name: String, email: String,
    val specialization: String
) : User(id, name, email, accessLevel = 3) {

    fun processClaim(claim: Claim, approve: Boolean) {
        if (approve) {
            println(" Менеджер $name одобрил выплату по случаю ${claim.id}")
            claim.approve()
        } else {
            println(" Менеджер $name отклонил случай ${claim.id}")
            claim.reject()
        }
    }
}