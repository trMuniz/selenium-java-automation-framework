package com.thiagomuniz.automation.ui;

import com.thiagomuniz.automation.pages.CartPage;
import com.thiagomuniz.automation.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Shopping cart")
class CartTest extends BaseUiTest {

    @Test
    @DisplayName("adding a product updates the cart badge")
    void addProductUpdatesCartBadge() {
        InventoryPage inventory = loginAsStandardUser();

        inventory.addToCart("Sauce Labs Backpack");

        assertEquals(1, inventory.getCartBadgeCount());
    }

    @Test
    @DisplayName("added products appear in the cart")
    void addedProductsAppearInCart() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart("Sauce Labs Backpack");
        inventory.addToCart("Sauce Labs Bike Light");

        CartPage cart = inventory.openCart();

        assertEquals("Your Cart", cart.getTitle());
        assertEquals(
                List.of("Sauce Labs Backpack", "Sauce Labs Bike Light"),
                cart.getItemNames());
    }

    @Test
    @DisplayName("removing a product clears the cart badge")
    void removeProductClearsBadge() {
        InventoryPage inventory = loginAsStandardUser();
        inventory.addToCart("Sauce Labs Onesie");
        assertEquals(1, inventory.getCartBadgeCount());

        inventory.removeFromCart("Sauce Labs Onesie");

        assertEquals(0, inventory.getCartBadgeCount());
    }

    @Test
    @DisplayName("sorting by price low to high orders prices ascending")
    void sortByPriceLowToHigh() {
        InventoryPage inventory = loginAsStandardUser();

        inventory.sortBy("Price (low to high)");

        List<Double> prices = inventory.getProductPrices();
        List<Double> sorted = prices.stream().sorted().toList();
        assertEquals(sorted, prices);
        assertTrue(prices.get(0) < prices.get(prices.size() - 1));
    }
}
