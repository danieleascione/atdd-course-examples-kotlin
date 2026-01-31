package com.cd.acceptance.examples.stubdemo.dsl

import com.cd.acceptance.dsl.utils.DslContext
import com.cd.acceptance.examples.stubdemo.drivers.KYCCheckProtocolDriver

class AccountRegistrationDsl(
    private val context: DslContext,
    private val protocolDriver: KYCCheckProtocolDriver
) {
    fun approveAccount(name: String) {
        val resolvedName = context.alias(name)
        protocolDriver.approveAccount(resolvedName)
    }

    fun rejectAccount(name: String) {
        val resolvedName = context.alias(name)
        protocolDriver.rejectAccount(resolvedName)
    }
}
