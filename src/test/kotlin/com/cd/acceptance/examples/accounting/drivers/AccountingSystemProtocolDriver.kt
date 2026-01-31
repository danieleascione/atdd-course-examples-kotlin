package com.cd.acceptance.examples.accounting.drivers

interface AccountingSystemProtocolDriver {
    fun createAuthorisedAccount(name: String, password: String, role: String)

    fun submitInvoice(userName: String, invoiceName: String, purchaseOrder: String?, invoiceNumber: String?, items: List<String>?, total: String?)

    fun confirmInvoiceSubmitted(userName: String, invoice: String)

    fun confirmPendingAuthorisations(userName: String, pendingItem: String)
}
