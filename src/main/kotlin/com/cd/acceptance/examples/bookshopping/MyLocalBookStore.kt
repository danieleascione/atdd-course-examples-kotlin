package com.cd.acceptance.examples.bookshopping

class MyLocalBookStore {
    private val allBooks = mutableListOf<Book>()
    private val shoppingBasket = mutableListOf<Book>()

    fun addBook(book: Book) {
        allBooks.add(book)
    }

    fun findBooksByTitle(title: String): List<Book> {
        return allBooks.filter { it.title().contains(title) }
    }

    fun addToBasket(selectedBook: Book) {
        shoppingBasket.add(selectedBook)
    }

    fun listBasketItems(): List<Book> {
        return shoppingBasket
    }
}
