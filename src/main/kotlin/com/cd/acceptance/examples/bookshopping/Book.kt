package com.cd.acceptance.examples.bookshopping

class Book(
    private val title: String,
    private val author: String
) {
    fun isWrittenBy(author: String): Boolean {
        return this.author.contains(author)
    }

    fun title(): String {
        return title
    }
}
