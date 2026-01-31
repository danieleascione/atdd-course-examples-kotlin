package com.cd.acceptance.examples.bookshopping

class BookShoppingDsl(private val driver: BookShopDrivers) {

    fun searchForBook(title: String = "Continuous Delivery") {
        driver.searchForBook(title)
    }

    fun selectBook(author: String = "David Farley") {
        driver.selectBook(author)
    }

    fun addSelectedItemToShoppingBasket() {
        driver.addSelectedItemToShoppingBasket()
    }

    fun assertItemListedInShoppingBasket(item: String = "Continuous Delivery") {
        driver.assertListedInShoppingBasket(item)
    }

    fun checkOut(
        item: String = "Continuous Delivery",
        price: String = "£10.00",
        card: Card = Card("1234 5678 9101 0001", "12/23", "007")
    ) {
        driver.checkOut(item, price, card)
    }

    fun assertItemPurchased(item: String = "Continuous Delivery") {
        driver.assertItemPurchased(item)
    }

    fun goToStore() {
        driver.goToStore()
    }
}
