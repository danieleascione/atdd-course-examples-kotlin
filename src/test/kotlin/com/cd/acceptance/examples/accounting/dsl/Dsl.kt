package com.cd.acceptance.examples.accounting.dsl

import com.cd.acceptance.dsl.utils.DslContext
import com.cd.acceptance.examples.accounting.DummyAccountingSUT
import com.cd.acceptance.examples.accounting.ExternalKYCCheck
import com.cd.acceptance.examples.accounting.drivers.DummyAccountingSystemProtocolDriver
import org.junit.Before

open class Dsl {
    private val context = DslContext()

    protected lateinit var invoices: InvoicesDsl

    @Before
    fun setUp() {
        // In reality the Protocol Driver would connect to the real "System Under Test"
        // For the purpose of this example, we use a simple class to represent the SUT here.
        // A real Protocol Driver would do whatever it takes to translate from DSL to interactions with the SUT
        val sut = DummyAccountingSUT(AccountApproval())
        invoices = InvoicesDsl(context, DummyAccountingSystemProtocolDriver(sut))
    }

    private inner class AccountApproval : ExternalKYCCheck {
        override fun verifyAccount(name: String): Boolean {
            return true
        }
    }
}
