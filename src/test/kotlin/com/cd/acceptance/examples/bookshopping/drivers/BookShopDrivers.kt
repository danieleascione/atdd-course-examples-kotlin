package com.cd.acceptance.examples.bookshopping.drivers

import com.cd.acceptance.dsl.utils.ChannelFinder
import com.cd.acceptance.examples.bookshopping.BookShopDriver
import com.cd.acceptance.examples.bookshopping.Card

class BookShopDrivers : BookShopDriver {
    private val drivers = mutableMapOf<String, BookShopDriver>()

    init {
        drivers["Amazon"] = AmazonBookShopDriver()
        drivers["BookDepository"] = BookDepositoryBookShopDriver()
        drivers["MyLocalBookStore"] = MyLocalBookStoreBookShopDriver()
        drivers["default"] = MyLocalBookStoreBookShopDriver()
    }

    private fun driver(): BookShopDriver {
        val channels = ChannelFinder.listChannels()
        return drivers[channels[0]]!!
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
