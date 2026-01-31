package com.cd.acceptance.examples.accounting

import com.cd.acceptance.examples.accounting.dsl.Dsl
import org.junit.Test

class InvoiceSubmissionAcceptanceTest : Dsl() {

    @Test
    fun `should acknowledge invoice submission`() {
        invoices.createAuthorisedAccount(name = "InvoiceSubmitter1", role = UserRole.Submitter)
        invoices.submitInvoice(name = "InvoiceSubmitter1", invoice = "invoice1")
        invoices.confirmInvoiceSubmitted(name = "InvoiceSubmitter1", invoice = "invoice1")
    }

    @Test
    fun `should send submitted invoice to supervisor`() {
        invoices.createAuthorisedAccount(name = "InvoiceSubmitter1", role = UserRole.Submitter)
        invoices.createAuthorisedAccount(name = "Supervisor1", role = UserRole.AccountingSupervisor)
        invoices.submitInvoice(name = "InvoiceSubmitter1", invoice = "invoice1")
        invoices.confirmPendingAuthorisations(name = "Supervisor1", pendingItem = "invoice1")
    }
}
