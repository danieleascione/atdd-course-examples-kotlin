package com.cd.acceptance.examples.bookshopping

data class Book(
    val title: String,
    private val author: String
) {
    fun isWrittenBy(author: String): Boolean = this.author.contains(author)
}
