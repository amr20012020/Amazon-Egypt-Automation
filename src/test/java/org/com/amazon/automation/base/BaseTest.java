package org.com.amazon.automation.base;

import org.com.amazon.automation.config.ConfigReader;
import org.com.amazon.automation.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BaseTest {
    protected  WebDriver driver;

    @BeforeMethod
    public void setUp() {

        DriverFactory.initDriver();

        driver = DriverFactory.getDriver();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.getProperty("implicitWait")
                        )
                )
        );

        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.getProperty("pageLoadTimeout")
                        )
                )
        );


        driver.get(ConfigReader.getProperty("baseUrl"));
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(
                        ExpectedConditions.or(
                                ExpectedConditions.presenceOfElementLocated(
                                        By.id("twotabsearchtextbox")
                                ),
                                ExpectedConditions.titleIs("Amazon.eg")
                        )
                );
    }



    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}
