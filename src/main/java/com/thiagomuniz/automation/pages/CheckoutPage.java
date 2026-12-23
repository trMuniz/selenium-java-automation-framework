package com.thiagomuniz.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object covering the SauceDemo checkout flow (information, overview, complete). */
public class CheckoutPage extends BasePage {

    private final By firstNameField = By.cssSelector("[data-test='firstName']");
    private final By lastNameField = By.cssSelector("[data-test='lastName']");
    private final By postalCodeField = By.cssSelector("[data-test='postalCode']");
    private final By continueButton = By.cssSelector("[data-test='continue']");
    private final By finishButton = By.cssSelector("[data-test='finish']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By completeHeader = By.cssSelector("[data-test='complete-header']");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillCustomerInfo(String firstName, String lastName, String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
        click(continueButton);
        return this;
    }

    public String getTotal() {
        return textOf(totalLabel);
    }

    public CheckoutPage finish() {
        click(finishButton);
        return this;
    }

    public String getConfirmationMessage() {
        return textOf(completeHeader);
    }

    public String getErrorMessage() {
        return textOf(errorMessage);
    }
}
