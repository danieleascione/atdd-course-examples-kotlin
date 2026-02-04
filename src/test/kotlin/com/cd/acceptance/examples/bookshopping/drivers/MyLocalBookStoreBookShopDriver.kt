package com.cd.acceptance.examples.bookshopping.drivers

import com.cd.acceptance.examples.bookshopping.Book
import com.cd.acceptance.examples.bookshopping.BookShopDriver
import com.cd.acceptance.examples.bookshopping.Card
import com.cd.acceptance.examples.bookshopping.MyLocalBookStore
import org.junit.Assert

class MyLocalBookStoreBookShopDriver : BookShopDriver {
    private val store = MyLocalBookStore()
    private var booksByTitle: List<Book> = emptyList()
    private var selectedBook: Book? = null

    init {
        store.addBook(Book("Continuous Delivery", "David Farley & Jez Humble"))
        store.addBook(Book("Continuous Delivery for Dummies", "Someone Else"))
        store.addBook(Book("Continuous Delivery of Insulin", "Another Person"))
    }

    override fun searchForBook(title: String) {
        booksByTitle = store.findBooksByTitle(title)
    }

    override fun selectBook(author: String) {
        selectedBook = booksByTitle.find { it.isWrittenBy(author) }
    }

    override fun addSelectedItemToShoppingBasket() {
        val book = requireNotNull(selectedBook) { "No book selected" }
        store.addToBasket(book)
    }

    override fun assertListedInShoppingBasket(item: String) {
        val basket = store.listBasketItems()

        if (basket.none { it.title == item }) {
            Assert.fail("Item '$item' not found in shopping basket")
        }
    }

    override fun checkOut(item: String, price: String, card: Card) {
    }

    override fun assertItemPurchased(item: String) {
    }

    override fun goToStore() {
    }
}
