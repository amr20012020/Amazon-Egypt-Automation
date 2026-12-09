package org.com.amazon.automation.pages;

import org.com.amazon.automation.utilities.WaitUtilies;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AmazonHomePage extends BasePage{

    private final By searchBox =
            By.id("twotabsearchtextbox");

    private final By searchButton =
            By.id("nav-search-submit-button");

    private final By cartLink =
            By.id("nav-cart");

    private final By signInLink =
            By.id("nav-link-accountList");

    private final By searchResults =
            By.cssSelector("[data-component-type='s-search-result']");

    public boolean areSearchResultsDisplayed() {
        return wait.waitForVisibility(searchResults).isDisplayed();
    }



    public AmazonHomePage(WebDriver driver) {
        super(driver);
    }

    public void searchFor(String product){
        type(searchBox, product);
        click(searchButton);
    }

    public void openCart(){
        click(cartLink);
    }

    public boolean isSearchResultsPageOpened() {
        return wait.waitForUrlContains("/s?");
    }
    public void openSignIn(){
        click(signInLink);
    }

    public boolean isSearchBoxDisplayed(){
        return wait.waitForVisibility(searchBox).isDisplayed();
    }

}
