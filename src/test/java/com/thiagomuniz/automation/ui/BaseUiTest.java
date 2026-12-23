package com.thiagomuniz.automation.ui;

import com.thiagomuniz.automation.pages.InventoryPage;
import com.thiagomuniz.automation.pages.LoginPage;
import com.thiagomuniz.automation.utils.DriverFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;

/**
 * Base class for UI tests: creates a fresh browser per test, quits it
 * afterwards, and captures a screenshot whenever a test fails.
 */
@ExtendWith(ScreenshotOnFailureExtension.class)
public abstract class BaseUiTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeEach
    void setUp() {
        driver = DriverFactory.createDriver();
        loginPage = new LoginPage(driver).open();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Logs in with the standard demo user and returns the inventory page. */
    protected InventoryPage loginAsStandardUser() {
        return loginPage.loginAs("standard_user", "secret_sauce");
    }
}
