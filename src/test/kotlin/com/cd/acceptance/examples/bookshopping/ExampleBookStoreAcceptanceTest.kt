package com.cd.acceptance.examples.bookshopping

import com.cd.acceptance.dsl.utils.Channel
import com.cd.acceptance.dsl.utils.Channels.Amazon
import com.cd.acceptance.dsl.utils.Channels.BookDepository
import org.junit.Test

class ExampleBookStoreAcceptanceTest : Dsl() {

    @Test
    @Channel(BookDepository, Amazon)
    fun `should add book to shopping basket`() {
        // Given
        shopping.searchForBook(title = "Continuous Delivery")
        shopping.selectBook(author = "David Farley")

        // When
        shopping.addSelectedItemToShoppingBasket()

        // Then
        shopping.assertItemListedInShoppingBasket(item = "Continuous Delivery")
    }
}
