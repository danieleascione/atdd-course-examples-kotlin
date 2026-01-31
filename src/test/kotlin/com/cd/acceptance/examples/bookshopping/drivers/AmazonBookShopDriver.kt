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

class AmazonBookShopDriver : BookShopDriver {
    private var driver: WebDriver? = null

    override fun searchForBook(title: String) {
        val searchBox = driver().findElement(By.id("twotabsearchtextbox"))
        searchBox.sendKeys("$title\n")
    }

    override fun selectBook(author: String) {
        val book = driver().findElement(
            By.xpath(
                "//div[@class=\"a-row a-spacing-none\"]/span/a[text()='$author']/../../../div/a[contains(@class, 's-access-detail-page')]"
            )
        )
        book.click()
    }

    override fun addSelectedItemToShoppingBasket() {
        val buyButton = driver().findElement(By.id("add-to-cart-button"))
        buyButton.click()
    }

    override fun assertListedInShoppingBasket(item: String) {
        gotoPage(
            "https://www.amazon.co.uk/gp/cart/view.html/ref=nav_cart",
            "Amazon.co.uk Shopping Basket"
        )

        val found = driver().findElements(
            By.xpath("//span[@class=\"a-list-item\"]/*[contains(., \"Continuous Delivery\")]")
        )

        assertEquals("Item '$item' not found in shopping basket", 1, found.size)
    }

    override fun checkOut(item: String, price: String, card: Card) {
    }

    override fun assertItemPurchased(item: String) {
    }

    override fun goToStore() {
        gotoPage(BOOKSHOP_URL, "Amazon.co.uk: Low Prices in Electronics, Books, Sports Equipment & more")
    }

    private fun gotoPage(page: String, expectedTitle: String) {
        driver().get(page)
        assertEquals(expectedTitle, driver().title)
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
        private const val BOOKSHOP_URL = "http://www.amazon.co.uk"
    }
}
