package com.cd.acceptance.examples.bookshopping

interface BookShopDriver {
    fun searchForBook(title: String)

    fun selectBook(author: String)

    fun addSelectedItemToShoppingBasket()

    fun assertListedInShoppingBasket(item: String)

    fun checkOut(item: String, price: String, card: Card)

    fun assertItemPurchased(item: String)

    fun goToStore()
}
