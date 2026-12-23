package com.thiagomuniz.automation.pages;

import com.thiagomuniz.automation.config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object for the SauceDemo login page. */
public class LoginPage extends BasePage {

    private final By usernameField = By.cssSelector("[data-test='username']");
    private final By passwordField = By.cssSelector("[data-test='password']");
    private final By loginButton = By.cssSelector("[data-test='login-button']");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.BASE_URL);
        return this;
    }

    public InventoryPage loginAs(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return new InventoryPage(driver);
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
