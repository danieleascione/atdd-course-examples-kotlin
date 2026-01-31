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

    @Throws(UserAccessDeniedException::class)
    fun loginUser(name: String, password: String) {
        val user = registeredUsers[name]
        if (user == null || !user.validate(password)) {
            throw UserAccessDeniedException()
        }
        currentUsers[name] = user
    }

    @Throws(UserAccessDeniedException::class)
    fun submitInvoice(userName: String, invoice: Invoice) {
        val submittedInvoice = SubmittedInvoice(verifyAccessForUser(userName, UserRole.Submitter), invoice)
        submittedInvoices.add(submittedInvoice)
        pendingReview.add(submittedInvoice)
    }

    fun listSubmittedInvoices(): List<SubmittedInvoice> {
        return submittedInvoices
    }

    @Throws(UserAccessDeniedException::class)
    fun listInvoicesPendingReview(userName: String): List<SubmittedInvoice> {
        verifyAccessForUser(userName, UserRole.AccountingSupervisor)
        return pendingReview
    }

    @Throws(UserAccessDeniedException::class)
    private fun verifyAccessForUser(userName: String, permissionRequired: UserRole): User {
        val user = currentUsers[userName]
        if (user == null || !user.hasPermission(permissionRequired)) {
            throw UserAccessDeniedException()
        }
        return user
    }
}
