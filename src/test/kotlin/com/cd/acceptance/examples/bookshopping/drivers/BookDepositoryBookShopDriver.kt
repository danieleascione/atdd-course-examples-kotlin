package com.cd.acceptance.examples.bookshopping.drivers

import com.cd.acceptance.examples.bookshopping.BookShopDriver
import com.cd.acceptance.examples.bookshopping.Card
import junit.framework.TestCase.assertEquals
import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.remote.RemoteWebDriver
import java.net.MalformedURLException
import java.net.URL

class BookDepositoryBookShopDriver : BookShopDriver {
    private var driver: WebDriver? = null

    override fun searchForBook(title: String) {
        gotoPage(BOOKSHOP_URL, "Book Depository: Millions of books with free delivery worldwide")
        val searchBox = driver().findElement(By.name("searchTerm"))
        searchBox.sendKeys("$title\n")
    }

    override fun selectBook(author: String) {
        val book = driver().findElement(
            By.xpath(
                "//div[@class=\"book-item\"]/div/p/a[text()='${getAuthor(author)}']/../../../div[@class=\"item-info\"]/h3/a"
            )
        )
        book.click()
    }

    override fun addSelectedItemToShoppingBasket() {
        val buyButton = driver().findElement(By.className("add-to-basket"))
        buyButton.click()
    }

    override fun assertListedInShoppingBasket(item: String) {
        gotoPage("https://www.bookdepository.com/basket", "Your basket")
    }

    override fun checkOut(item: String, price: String, card: Card) {
    }

    override fun assertItemPurchased(item: String) {
    }

    override fun goToStore() {
    }

    private fun gotoPage(url: String, expectedTitle: String) {
        driver().get(url)
        val title = driver().title
        assertEquals(expectedTitle, title)
    }

    private fun getAuthor(author: String): String {
        return if ("David Farley" == author) {
            "Jez Humble" // Hack because Jez is more famous than me :)
        } else {
            author
        }
    }

    private fun driver(): WebDriver {
        if (driver == null) {
            try {
                driver = RemoteWebDriver(URL("http://localhost:4444/wd/hub/"), ChromeOptions())
            } catch (e: MalformedURLException) {
                e.printStackTrace()
            }
        }
        return driver!!
    }

    companion object {
        private const val BOOKSHOP_URL = "http://www.bookdepository.com/"
    }
}
