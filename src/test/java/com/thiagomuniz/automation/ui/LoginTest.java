package com.thiagomuniz.automation.ui;

import com.thiagomuniz.automation.pages.InventoryPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Login")
class LoginTest extends BaseUiTest {

    @Test
    @DisplayName("standard user logs in and lands on the inventory page")
    void standardUserCanLogin() {
        InventoryPage inventory = loginAsStandardUser();

        assertEquals("Products", inventory.getTitle());
        assertEquals(6, inventory.getProductCount());
    }

    @Test
    @DisplayName("locked out user sees an error message")
    void lockedOutUserCannotLogin() {
        loginPage.loginAs("locked_out_user", "secret_sauce");

        assertTrue(loginPage.isErrorDisplayed());
        assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    @Test
    @DisplayName("wrong password shows a credentials error")
    void wrongPasswordShowsError() {
        loginPage.loginAs("standard_user", "wrong_password");

        assertTrue(loginPage.isErrorDisplayed());
        assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }
}
