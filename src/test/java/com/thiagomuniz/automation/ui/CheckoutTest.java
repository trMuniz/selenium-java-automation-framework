package com.thiagomuniz.automation.ui;

import com.thiagomuniz.automation.pages.CheckoutPage;
import com.thiagomuniz.automation.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Checkout")
class CheckoutTest extends BaseUiTest {

    @Test
    @DisplayName("complete purchase shows the thank-you confirmation")
    void completePurchase() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart("Sauce Labs Backpack");

        CheckoutPage checkout = inventory.openCart().checkout();
        checkout.fillCustomerInfo("Thiago", "Muniz", "32819");

        assertTrue(checkout.getTotal().startsWith("Total: $"));

        checkout.finish();

        assertEquals("Thank you for your order!", checkout.getConfirmationMessage());
    }

    @Test
    @DisplayName("checkout without first name shows a validation error")
    void checkoutRequiresFirstName() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart("Sauce Labs Bike Light");

        CheckoutPage checkout = inventory.openCart().checkout();
        checkout.fillCustomerInfo("", "Muniz", "32819");

        assertTrue(checkout.getErrorMessage().contains("First Name is required"));
    }
}
