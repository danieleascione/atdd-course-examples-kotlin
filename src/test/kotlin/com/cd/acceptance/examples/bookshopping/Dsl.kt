package com.cd.acceptance.examples.bookshopping

import org.junit.Before

open class Dsl {
    lateinit var shopping: BookShoppingDsl

    @Before
    fun setUp() {
        shopping = BookShoppingDsl(BookShopDrivers())
    }
}
