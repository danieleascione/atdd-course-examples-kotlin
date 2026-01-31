package com.cd.acceptance.examples.accounting

class Invoice(
    val invoiceName: String,
    private val purchaseOrder: String?,
    private val invoiceNumber: String?,
    private val items: List<String>?,
    private val total: String?
)
