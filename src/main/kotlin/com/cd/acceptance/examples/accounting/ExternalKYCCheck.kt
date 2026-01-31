package com.cd.acceptance.examples.accounting

interface ExternalKYCCheck {
    fun verifyAccount(name: String): Boolean
}
