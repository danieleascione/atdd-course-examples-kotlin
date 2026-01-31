package com.cd.acceptance.examples.bookshopping

import com.cd.acceptance.dsl.utils.Channel
import com.cd.acceptance.dsl.utils.Channels.Amazon
import org.junit.Test

class ExampleAmazonAcceptanceTest : Dsl() {

    @Test
    @Channel(Amazon)
    fun `should add book to shopping basket`() {
        shopping.searchForBook(title = "Continuous Delivery")
        shopping.selectBook(author = "David Farley")

        shopping.addSelectedItemToShoppingBasket()

        shopping.assertItemListedInShoppingBasket(item = "Continuous Delivery")
    }

    @Test
    @Channel(Amazon)
    fun `should buy book with credit card`() {
        shopping.goToStore()

        shopping.searchForBook(title = "Continuous Delivery")
        shopping.selectBook(author = "David Farley")
        shopping.addSelectedItemToShoppingBasket()

        shopping.checkOut(item = "Continuous Delivery")

        shopping.assertItemPurchased(item = "Continuous Delivery")
    }
}
