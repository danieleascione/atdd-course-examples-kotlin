package feature

import com.cd.acceptance.examples.bookshopping.CucumberDsl
import io.cucumber.java.en.Given
import io.cucumber.java.en.Then
import io.cucumber.java.en.When

class AddBookToBasketSteps {
    private val dsl = CucumberDsl()

    @Given("^I search for books about \"([^\"]*)\"$")
    fun i_search_for_books_about(subject: String) {
        dsl.shopping.searchForBook(subject)
    }

    @Given("^I select a book by \"([^\"]*)\"$")
    fun i_select_a_book_by(author: String) {
        dsl.shopping.selectBook(author)
    }

    @When("^I add my selected book to my shopping-basket$")
    fun i_add_my_selected_book_to_my_shopping_basket() {
        dsl.shopping.addSelectedItemToShoppingBasket()
    }

    @Then("^I can see the book \"([^\"]*)\" listed in my shopping-basket$")
    fun i_can_see_the_book_listed_in_my_shopping_basket(title: String) {
        dsl.shopping.assertItemListedInShoppingBasket(title)
    }
}
