package org.example.stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.example.pages.AmazonPage;
import org.springframework.beans.factory.annotation.Value;

public class AmazonSteps {

    @Autowired
    private AmazonPage amazonPage;

    @Value("${base.url}")
    private String baseUrl;

    private Playwright playwright;
    private Browser browser;
    private Page page;
    private String initialCartCount = "0";

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setChannel("chrome")
                .setHeadless(false)); // Slow down for visibility
        page = browser.newPage();
        amazonPage.setPage(page);
    }

    @After
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }

    // Scenario 1: Search for a product and verify search results
    @Given("user navigates to Amazon home page")
    public void userNavigatesToAmazonHome() {
        amazonPage.navigateToAmazon(baseUrl);
        // Get initial cart count
        initialCartCount = amazonPage.getCartCount();
    }

    @When("user enters search term {string}")
    public void userEntersSearchTerm(String searchTerm) {
        amazonPage.searchProduct(searchTerm);
    }

    @Then("user should see search results with {string}")
    public void userShouldSeeSearchResults(String searchTerm) {
        boolean resultsFound = amazonPage.areSearchResultsDisplayed(searchTerm);
        assert resultsFound : "Search results not found for: " + searchTerm;
    }

    @Then("user should see product listings on the page")
    public void userShouldSeeProductListings() {
        boolean listingsVisible = amazonPage.areProductListingsVisible();
        assert listingsVisible : "Product listings are not visible";
    }

    // Scenario 2: Add product to cart and verify cart item count
    @When("user selects the first product from search results")
    public void userSelectsFirstProduct() {
        amazonPage.selectFirstProduct();
    }

    @When("user clicks add to cart button")
    public void userClicksAddToCart() {
        amazonPage.clickAddToCart();
    }

    @Then("user should see success message for adding to cart")
    public void userShouldSeeSuccessMessage() {
        boolean successMessageVisible = amazonPage.isAddToCartSuccessMessageVisible();
        assert successMessageVisible : "Add to cart success message not found";
    }

    @Then("user should see cart item count updated")
    public void userShouldSeeCartCountUpdated() {
        boolean cartUpdated = amazonPage.isCartCountUpdated(initialCartCount);
        assert cartUpdated : "Cart count was not updated";
    }
}

