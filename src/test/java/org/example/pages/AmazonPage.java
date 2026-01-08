package org.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import org.springframework.stereotype.Component;

@Component
public class AmazonPage {

    private Page page;

    // Amazon selectors
    private static final String SEARCH_INPUT = "input[id='twotabsearchtextbox']";
    private static final String SEARCH_BUTTON = "input[id='nav-go']";
    private static final String SEARCH_RESULTS_TITLE = "div[data-component-type='s-search-result']";
    private static final String FIRST_PRODUCT = "div[data-component-type='s-search-result'] h2 a";
    private static final String ADD_TO_CART_BUTTON = "input[id='add-to-cart-button']";
    private static final String CART_COUNT = "span[id='nav-cart-count']";
    private static final String ADD_TO_CART_SUCCESS = "div[class*='success']";
    private static final String PRODUCT_PRICE = "span[class='a-price-whole']";

    public void setPage(Page page) {
        this.page = page;
    }

    public void navigateToAmazon(String url) {
        try {
            page.navigate(url);
            // Wait a bit for dynamic content
            page.waitForTimeout(2000);
        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to Amazon: " + e.getMessage());
        }
    }

    public void searchProduct(String searchTerm) {
        try {
            // Wait for search input to be visible
            page.waitForSelector(SEARCH_INPUT, new Page.WaitForSelectorOptions().setTimeout(10000));
            page.fill(SEARCH_INPUT, searchTerm);
        } catch (Exception e) {
            throw new RuntimeException("Failed to search product: " + e.getMessage());
        }
    }

    public boolean areSearchResultsDisplayed(String searchTerm) {
        try {
            page.waitForSelector(SEARCH_RESULTS_TITLE, new Page.WaitForSelectorOptions().setTimeout(10000));
            // Check if page title contains search term
            String pageContent = page.content();
            return pageContent.toLowerCase().contains(searchTerm.toLowerCase());
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areProductListingsVisible() {
        try {
            page.waitForSelector(SEARCH_RESULTS_TITLE, new Page.WaitForSelectorOptions().setTimeout(10000));
            int resultCount = page.locator(SEARCH_RESULTS_TITLE).count();
            return resultCount > 0;
        } catch (Exception e) {
            return false;
        }
    }

    public void selectFirstProduct() {
        try {
            page.waitForSelector(FIRST_PRODUCT, new Page.WaitForSelectorOptions().setTimeout(10000));
            page.click(FIRST_PRODUCT);
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            page.waitForTimeout(1500);
        } catch (Exception e) {
            throw new RuntimeException("Failed to select first product: " + e.getMessage());
        }
    }

    public void clickAddToCart() {
        try {
            page.waitForSelector(ADD_TO_CART_BUTTON, new Page.WaitForSelectorOptions().setTimeout(10000));
            page.click(ADD_TO_CART_BUTTON);
            page.waitForLoadState(LoadState.DOMCONTENTLOADED);
            page.waitForTimeout(1500);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click add to cart button: " + e.getMessage());
        }
    }

    public boolean isAddToCartSuccessMessageVisible() {
        try {
            // Wait for success message or notification
            page.waitForSelector("div[class*='a-alert-success']", new Page.WaitForSelectorOptions().setTimeout(5000));
            return true;
        } catch (Exception e) {
            // Alternative check - look for "Added to Cart" text
            try {
                String pageContent = page.content();
                return pageContent.contains("Added to Cart") || pageContent.contains("added to your");
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public boolean isCartCountUpdated(String initialCount) {
        try {
            page.waitForSelector(CART_COUNT, new Page.WaitForSelectorOptions().setTimeout(5000));
            String cartCount = page.locator(CART_COUNT).textContent();
            return cartCount != null && !cartCount.equals(initialCount);
        } catch (Exception e) {
            return false;
        }
    }

    public String getCartCount() {
        try {
            return page.locator(CART_COUNT).textContent();
        } catch (Exception e) {
            return "0";
        }
    }

    public void waitForPageToLoad() {
        page.waitForLoadState(LoadState.DOMCONTENTLOADED);
    }
}

