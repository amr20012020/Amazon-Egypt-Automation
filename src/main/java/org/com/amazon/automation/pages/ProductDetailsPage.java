package org.com.amazon.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductDetailsPage extends BasePage{

    // Locators
    private final By productTitle =
            By.id("productTitle");

    private final By productPrice =
            By.cssSelector(".a-price .a-offscreen");

    private final By addToCartButton =
            By.id("add-to-cart-button");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }


    public String getProductTitle() {
        return wait.waitForVisibility(productTitle).getText().trim();
    }


    public String getProductPrice() {

        List<WebElement> prices =
                driver.findElements(
                        By.cssSelector(
                                "#corePrice_feature_div .a-offscreen"
                        )
                );

        for (WebElement price : prices) {

            String priceText =
                    price.getDomProperty("textContent");

            if (priceText != null && !priceText.isBlank()) {

                return priceText.trim();
            }
        }
        return "";
    }



    public boolean isAddToCartButtonDisplayed(){
        return wait.waitForVisibility(addToCartButton).isDisplayed();
    }


}
