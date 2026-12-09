
package org.com.amazon.automation.tests;

import org.com.amazon.automation.base.BaseTest;
import org.com.amazon.automation.pages.AmazonHomePage;
import org.com.amazon.automation.pages.BasePage;
import org.com.amazon.automation.pages.SearchResultsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.com.amazon.automation.pages.ProductDetailsPage;

import java.util.List;

public class AmazonHomeTest extends BaseTest {

    @DataProvider(name = "searchProducts")
    public Object[][] searchProducts() {
        return new Object[][] {
                {"laptop"},
                {"iphone"},
                {"Samsung"},
                {"Headphones"}
        };
    }

    @Test(dataProvider = "searchProducts")
    public void verifyAmazonSearch(String product) {

        AmazonHomePage homePage = new AmazonHomePage(driver);

        Assert.assertTrue(
                homePage.isSearchBoxDisplayed(),
                "Amazon search box is not displayed"
        );

        homePage.searchFor(product);

        Assert.assertTrue(
                homePage.isSearchResultsPageOpened(),
                "Search results page was not opened for: " + product
        );

        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        Assert.assertTrue(
                resultsPage.areSearchResultsAvailable(),
                "No search results found for: " + product
        );

        List<String> titles = resultsPage.getProductTitles();

        Assert.assertFalse(
                titles.isEmpty(),
                "Product titles were not found for: " + product
        );

        Assert.assertTrue(
                resultsPage.areProductPricesAvailable(),
                "Product prices were not found for: " + product
        );

        System.out.println("Search keyword: " + product);

        System.out.println("Results count: " +
                resultsPage.getSearchResultsCount());

        System.out.println("First product: " +
                titles.get(0));

        List<String> prices = resultsPage.getProductPrices();

        if (!prices.isEmpty()) {
            System.out.println("First available price: " +
                    prices.get(0));
        }
    }

    @Test
    public void verifyProductDetails() {

        AmazonHomePage homePage = new AmazonHomePage(driver);

        homePage.searchFor("Laptop");

        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        resultsPage.acceptCookiesIfDisplayed();

        // Verify search results
        Assert.assertTrue(
                resultsPage.areSearchResultsAvailable(),
                "No search results found"
        );

        System.out.println("Search Results Count: " +
                resultsPage.getSearchResultsCount());

        // Verify product prices
        Assert.assertTrue(
                resultsPage.areProductPricesAvailable(),
                "Product prices are not available"
        );

        // Open first product
        resultsPage.openFirstProduct();

        ProductDetailsPage productPage = new ProductDetailsPage(driver);

        // Verify product title
        String title = productPage.getProductTitle();

        Assert.assertFalse(
                title.isBlank(),
                "Product title is empty"
        );

        // Verify product price
        String price = productPage.getProductPrice();

        Assert.assertFalse(
                price.isBlank(),
                "Product price is empty"
        );

        // Verify Add To Cart button
        Assert.assertTrue(
                productPage.isAddToCartButtonDisplayed(),
                "Add To Cart button is not displayed"
        );

        System.out.println("Product Title: " + title);
        System.out.println("Product Price: " + price);
        System.out.println("Add To Cart Button: Displayed");
    }

}
