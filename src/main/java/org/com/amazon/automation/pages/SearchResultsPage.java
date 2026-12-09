
package org.com.amazon.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class SearchResultsPage extends BasePage {

    private static final By searchResults =
            By.cssSelector("[data-component-type='s-search-result']");

    private static final By productTitles =
            By.cssSelector("h2 span");

    private static final By productPrices =
            By.cssSelector(
                    "[data-component-type='s-search-result'] .a-price .a-offscreen"
            );
    private final By firstProductLink =
            By.xpath(
                    "(//*[@data-component-type='s-search-result']" +
                            "[not(.//span[contains(@class,'puis-sponsored-label-text')])]" +
                            "//h2/ancestor::a[1])[1]"
            );
    private final By cookieAcceptButton =
            By.cssSelector("#sp-cc-accept");
    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public int getSearchResultsCount() {
        return driver.findElements(searchResults).size();
    }


    public void openFirstProduct(){
        WebElement firstProduct =
                wait.waitForClickability(firstProductLink);

        System.out.println("Product URL: " +
                firstProduct.getAttribute("href"));

        firstProduct.click();

        wait.waitForUrlContains("/dp/");
    }
    public List<String> getProductTitles() {
        return driver.findElements(searchResults)
                .stream()
                .map(result -> result.findElements(productTitles))
                .filter(elements -> !elements.isEmpty())
                .map(elements -> elements.get(0).getText().trim())
                .filter(title -> !title.isBlank())
                .collect(Collectors.toList());
    }

    public List<String> getProductPrices() {
        return driver.findElements(productPrices)
                .stream()
                .map(element -> element.getDomProperty("textContent"))
                .map(String::trim)
                .filter(price -> !price.isBlank())
                .collect(Collectors.toList());
    }



    public void acceptCookiesIfDisplayed() {

        List<WebElement> buttons =
                driver.findElements(cookieAcceptButton);

        if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {

            wait.waitForClickability(cookieAcceptButton).click();

            wait.waitForInvisibility(
                    By.id("cos-banner")
            );

            System.out.println("Cookie banner accepted.");

        } else {
            System.out.println("Cookie banner not displayed.");
        }
    }

    public boolean areSearchResultsAvailable() {
        return getSearchResultsCount() > 0;
    }

    public boolean areProductPricesAvailable() {
        return !getProductPrices().isEmpty();
    }
}
