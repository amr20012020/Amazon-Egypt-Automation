package org.com.amazon.automation.pages;

import org.com.amazon.automation.utilities.WaitUtilies;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected static WebDriver driver;
    protected WaitUtilies wait;

  public BasePage(WebDriver driver) {
      this.driver = driver;
      this.wait = new WaitUtilies(driver);
  }

  protected void click(By locator) {
      wait.waitForClickability(locator).click();
  }

  protected void type(By locator, String text) {
      WebElement element = driver.findElement(locator);
      element.clear();
      element.sendKeys(text);
  }

    protected String getText(By locator) {
        return wait.waitForVisibility(locator).getText();
    }

    protected String getPageTitle() {
      return driver.getTitle();
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
