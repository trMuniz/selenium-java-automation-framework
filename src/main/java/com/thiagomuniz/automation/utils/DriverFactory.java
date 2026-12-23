package com.thiagomuniz.automation.utils;

import com.thiagomuniz.automation.config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Creates and disposes WebDriver instances. Selenium Manager (built into
 * Selenium 4) resolves the matching ChromeDriver automatically, so no manual
 * driver download or path setup is required.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        String chromeBinary = System.getProperty("chrome.binary");
        if (chromeBinary != null && !chromeBinary.isBlank()) {
            options.setBinary(chromeBinary);
        }
        if (Config.HEADLESS) {
            options.addArguments("--headless=new");
        }
        // Required in most CI containers; harmless locally.
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu",
                "--remote-allow-origins=*", "--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.manage().window().maximize();
        return driver;
    }
}
