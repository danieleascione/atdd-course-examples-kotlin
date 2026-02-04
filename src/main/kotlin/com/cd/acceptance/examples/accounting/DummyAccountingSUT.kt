package com.cd.acceptance.examples.accounting

class DummyAccountingSUT(private val kycCheck: ExternalKYCCheck) {
    private val registeredUsers = mutableMapOf<String, User>()
    private val currentUsers = mutableMapOf<String, User>()
    private val submittedInvoices = mutableListOf<SubmittedInvoice>()
    private val pendingReview = mutableListOf<SubmittedInvoice>()

    fun registerUser(name: String, password: String, role: UserRole) {
        if (kycCheck.verifyAccount(name)) {
            registeredUsers[name] = User(name, password, role)
        }
    }

    fun loginUser(name: String, password: String) {
        val user = registeredUsers[name] ?: throw UserAccessDeniedException()
        if (!user.validate(password)) {
            throw UserAccessDeniedException()
        }
        currentUsers[name] = user
    }

    fun submitInvoice(userName: String, invoice: Invoice) {
        val submittedInvoice = SubmittedInvoice(verifyAccessForUser(userName, UserRole.Submitter), invoice)
        submittedInvoices.add(submittedInvoice)
        pendingReview.add(submittedInvoice)
    }

    fun listSubmittedInvoices(): List<SubmittedInvoice> = submittedInvoices.toList()

    fun listInvoicesPendingReview(userName: String): List<SubmittedInvoice> {
        verifyAccessForUser(userName, UserRole.AccountingSupervisor)
        return pendingReview.toList()
    }

    private fun verifyAccessForUser(userName: String, permissionRequired: UserRole): User {
        val user = currentUsers[userName] ?: throw UserAccessDeniedException()
        if (!user.hasPermission(permissionRequired)) {
            throw UserAccessDeniedException()
        }
        return user
    }
}
