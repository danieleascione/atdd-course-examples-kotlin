package com.cd.acceptance.examples.stubdemo.drivers

class KYCCheckProtocolDriver(private val kycCheck: StubExternalKYCCheck) {

    fun approveAccount(account: String) {
        kycCheck.onVerifyApproveAccount(account)
    }

    fun rejectAccount(account: String) {
        kycCheck.onVerifyRejectAccount(account)
    }
}
