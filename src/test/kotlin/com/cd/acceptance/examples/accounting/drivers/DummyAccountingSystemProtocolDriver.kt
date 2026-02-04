package com.cd.acceptance.examples.accounting.drivers

import com.cd.acceptance.examples.accounting.*
import junit.framework.TestCase.fail

class DummyAccountingSystemProtocolDriver(
    private val accountingSystem: DummyAccountingSUT
) : AccountingSystemProtocolDriver {

    override fun createAuthorisedAccount(name: String, password: String, role: String) {
        try {
            accountingSystem.registerUser(name, password, UserRole.valueOf(role))
            accountingSystem.loginUser(name, password)
        } catch (e: UserAccessDeniedException) {
            fail("Unable to create authorised account for: $name")
        }
    }

    override fun submitInvoice(
        userName: String,
        invoiceName: String,
        purchaseOrder: String?,
        invoiceNumber: String?,
        items: List<String>?,
        total: String?
    ) {
        try {
            val invoice = Invoice(invoiceName, purchaseOrder, invoiceNumber, items, total)
            accountingSystem.submitInvoice(userName, invoice)
        } catch (e: UserAccessDeniedException) {
            fail("User '$userName' does not have permission to submit invoices")
        }
    }

    override fun confirmInvoiceSubmitted(userName: String, invoice: String) {
        val invoices = accountingSystem.listSubmittedInvoices()
        val found = invoices.any { it.user.name == userName && it.invoice.invoiceName == invoice }
        if (!found) {
            fail("Invoice '$invoice' does not exist!")
        }
    }

    override fun confirmPendingAuthorisations(userName: String, pendingItem: String) {
        try {
            val invoices = accountingSystem.listInvoicesPendingReview(userName)
            val found = invoices.any { it.invoice.invoiceName == pendingItem }
            if (!found) {
                fail("'$pendingItem' Is not pending review!")
            }
        } catch (e: UserAccessDeniedException) {
            fail("Access Denied for User '$userName'")
        }
    }
}
