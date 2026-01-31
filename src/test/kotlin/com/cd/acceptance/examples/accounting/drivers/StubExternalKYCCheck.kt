package com.cd.acceptance.examples.accounting.drivers

import com.cd.acceptance.examples.accounting.ExternalKYCCheck

class StubExternalKYCCheck : ExternalKYCCheck {
    private val validUsers = mutableSetOf<String>()

    fun onVerifyApproveAccount(account: String) {
        validUsers.add(account)
    }

    fun onVerifyRejectAccount(account: String) {
        validUsers.remove(account)
    }

    override fun verifyAccount(name: String): Boolean {
        return validUsers.contains(name)
    }
}
