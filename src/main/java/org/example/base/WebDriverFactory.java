package org.example.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class WebDriverFactory {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();


    public static WebDriver getDriver() {
        if (driver.get() == null) {
            ChromeOptions options = new ChromeOptions();
            String headless = System.getProperty("headless", "false");
            if (headless.equalsIgnoreCase("true")) {
// Use new headless mode flag for recent Chrome versions
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1920,1080");
            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver(options));
        }
        return driver.get();
    }


    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}