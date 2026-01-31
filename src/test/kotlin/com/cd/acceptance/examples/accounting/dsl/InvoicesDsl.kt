package com.cd.acceptance.examples.accounting.dsl

import com.cd.acceptance.dsl.utils.DslContext
import com.cd.acceptance.examples.accounting.UserRole
import com.cd.acceptance.examples.accounting.drivers.AccountingSystemProtocolDriver

class InvoicesDsl(
    private val context: DslContext,
    private val driver: AccountingSystemProtocolDriver
) {
    fun createAuthorisedAccount(
        name: String,
        role: UserRole = UserRole.Accountant,
        password: String = "password123"
    ) {
        val resolvedName = context.alias(name)
        driver.createAuthorisedAccount(resolvedName, password, role.name)
    }

    fun submitInvoice(
        name: String,
        invoice: String = "anInvoice",
        purchaseOrder: String = "po1",
        invoiceNumber: String? = null,
        total: String = "0",
        items: List<String>? = null
    ) {
        val resolvedName = context.alias(name)
        val resolvedInvoiceNumber = invoiceNumber ?: context.sequenceNumberForName("InvoiceNo", 1)
        driver.submitInvoice(resolvedName, invoice, purchaseOrder, resolvedInvoiceNumber, items, total)
    }

    fun confirmInvoiceSubmitted(
        name: String,
        invoice: String = "anInvoice"
    ) {
        val resolvedName = context.alias(name)
        driver.confirmInvoiceSubmitted(resolvedName, invoice)
    }

    fun confirmPendingAuthorisations(
        name: String,
        pendingItem: String = "someItem"
    ) {
        val resolvedName = context.alias(name)
        driver.confirmPendingAuthorisations(resolvedName, pendingItem)
    }

    fun confirmInvoiceRejected(name: String) {
        // Not implemented
    }
}
