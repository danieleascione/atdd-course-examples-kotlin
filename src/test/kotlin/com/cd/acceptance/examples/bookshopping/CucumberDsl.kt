package com.cd.acceptance.examples.bookshopping

class CucumberDsl {
    @JvmField
    val shopping: BookShoppingDsl = BookShoppingDsl(BookShopDrivers())
}
