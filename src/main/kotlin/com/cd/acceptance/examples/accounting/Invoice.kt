package com.cd.acceptance.examples.accounting

data class Invoice(
    val invoiceName: String,
    val purchaseOrder: String? = null,
    val invoiceNumber: String? = null,
    val items: List<String>? = null,
    val total: String? = null
)
