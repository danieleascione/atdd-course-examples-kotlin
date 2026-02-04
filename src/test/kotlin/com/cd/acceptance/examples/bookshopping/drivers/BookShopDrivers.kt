package com.cd.acceptance.examples.bookshopping.drivers

import com.cd.acceptance.dsl.utils.ChannelFinder
import com.cd.acceptance.examples.bookshopping.BookShopDriver
import com.cd.acceptance.examples.bookshopping.Card

class BookShopDrivers : BookShopDriver {
    private val drivers = mapOf(
        "Amazon" to AmazonBookShopDriver(),
        "BookDepository" to BookDepositoryBookShopDriver(),
        "MyLocalBookStore" to MyLocalBookStoreBookShopDriver(),
        "default" to MyLocalBookStoreBookShopDriver()
    )

    private fun driver(): BookShopDriver {
        val channels = ChannelFinder.listChannels()
        return drivers.getValue(channels.first())
    }

    override fun searchForBook(title: String) {
        driver().searchForBook(title)
    }

    override fun selectBook(author: String) {
        driver().selectBook(author)
    }

    override fun addSelectedItemToShoppingBasket() {
        driver().addSelectedItemToShoppingBasket()
    }

    override fun assertListedInShoppingBasket(item: String) {
        driver().assertListedInShoppingBasket(item)
    }

    override fun checkOut(item: String, price: String, card: Card) {
        driver().checkOut(item, price, card)
    }

    override fun assertItemPurchased(item: String) {
        driver().assertItemPurchased(item)
    }

    override fun goToStore() {
    }
}
