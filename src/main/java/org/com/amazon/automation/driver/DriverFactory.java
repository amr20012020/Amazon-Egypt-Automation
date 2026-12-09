package org.com.amazon.automation.driver;

import org.com.amazon.automation.config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    public static void initDriver() {

        String browser = ConfigReader
                .getProperty("browser")
                .toLowerCase();

        switch (browser) {

            case "chrome":

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--start-maximized");

                driver.set(new ChromeDriver(options));
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
