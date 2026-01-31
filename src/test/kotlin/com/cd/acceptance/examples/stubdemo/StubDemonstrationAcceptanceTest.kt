package com.cd.acceptance.examples.stubdemo

import com.cd.acceptance.examples.accounting.UserRole
import com.cd.acceptance.examples.stubdemo.dsl.Dsl
import junit.framework.AssertionFailedError
import junit.framework.TestCase.assertTrue
import org.junit.Test

class StubDemonstrationAcceptanceTest : Dsl() {

    @Test
    fun `should allow invoice submission for approved accounts`() {
        accounts.approveAccount(name = "InvoiceSubmitter1")
        invoices.createAuthorisedAccount(name = "InvoiceSubmitter1", role = UserRole.Submitter)
        invoices.submitInvoice(name = "InvoiceSubmitter1", invoice = "invoice1")
        invoices.confirmInvoiceSubmitted(name = "InvoiceSubmitter1", invoice = "invoice1")
    }

    @Test
    fun `should reject invoice submission for rejected accounts`() {
        try {
            accounts.rejectAccount(name = "InvoiceSubmitter1")
            invoices.createAuthorisedAccount(name = "InvoiceSubmitter1", role = UserRole.Submitter)
        } catch (e: AssertionFailedError) {
            assertTrue(e.message!!.startsWith("Unable to create authorised account for: "))
        }
    }
}
