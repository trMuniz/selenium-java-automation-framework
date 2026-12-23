package com.thiagomuniz.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

/** Page object for the SauceDemo product inventory page. */
public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return textOf(pageTitle);
    }

    public int getProductCount() {
        wait.until(d -> !d.findElements(inventoryItems).isEmpty());
        return driver.findElements(inventoryItems).size();
    }

    public List<String> getProductNames() {
        return driver.findElements(itemNames).stream().map(WebElement::getText).toList();
    }

    public List<Double> getProductPrices() {
        return driver.findElements(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .toList();
    }

    /** Adds a product to the cart by its display name, e.g. "Sauce Labs Backpack". */
    public InventoryPage addToCart(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='add-to-cart-" + slug + "']"));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("[data-test='remove-" + slug + "']")));
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        String slug = productName.toLowerCase().replace(" ", "-");
        click(By.cssSelector("[data-test='remove-" + slug + "']"));
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .visibilityOfElementLocated(By.cssSelector("[data-test='add-to-cart-" + slug + "']")));
        return this;
    }

    public int getCartBadgeCount() {
        // The badge updates asynchronously after add/remove clicks; give the
        // UI a brief moment to settle before reading it.
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        List<WebElement> badge = driver.findElements(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }

    public void sortBy(String visibleText) {
        new Select(wait.until(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfElementLocated(sortDropdown)))
                .selectByVisibleText(visibleText);
        // Wait for the list to re-render in ascending price order.
        wait.until(d -> {
            List<Double> prices = getProductPrices();
            List<Double> sorted = prices.stream().sorted().toList();
            return prices.equals(sorted);
        });
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }
}
