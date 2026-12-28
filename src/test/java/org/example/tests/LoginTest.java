package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.InventoryPage;
import org.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * TestNG suite covering SauceDemo login scenarios using Page Object Model.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Verify standard_user can log in and reach the Inventory page")
    public void shouldLoginSuccessfullyWithStandardUser() {
        LoginPage loginPage = new LoginPage(driver).open();

        InventoryPage inventoryPage = loginPage.loginAs("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should be loaded after valid login");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products", "Inventory page title mismatch");
    }

    @Test(description = "Verify locked_out_user sees locked out error message")
    public void shouldShowErrorForLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver).open()
                .loginExpectingError("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed for locked_out_user");
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"standard_user", "wrong_password",
                        "Epic sadface: Username and password do not match any user in this service"},
                {"invalid_user", "secret_sauce",
                        "Epic sadface: Username and password do not match any user in this service"},
                {"", "secret_sauce",
                        "Epic sadface: Username is required"},
                {"standard_user", "",
                        "Epic sadface: Password is required"},
                {"", "",
                        "Epic sadface: Username is required"}
        };
    }

    @Test(dataProvider = "invalidCredentials", description = "Verify validation errors for invalid or empty credentials")
    public void shouldShowErrorForInvalidOrEmptyCredentials(
            String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver).open()
                .loginExpectingError(username, password);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
    }

    @Test(description = "Verify error banner can be dismissed by clicking close button")
    public void shouldDismissErrorBannerWhenCloseButtonClicked() {
        LoginPage loginPage = new LoginPage(driver).open()
                .loginExpectingError("", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should appear before dismissal");
        loginPage.dismissError();
        Assert.assertFalse(loginPage.isErrorDisplayed(), "Error banner should disappear after clicking close");
    }

    @Test(description = "Verify user can log out from Inventory page back to Login page")
    public void shouldLogoutSuccessfullyAfterLogin() {
        InventoryPage inventoryPage = new LoginPage(driver).open()
                .loginAs("standard_user", "secret_sauce");

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should be loaded");

        LoginPage loginPage = inventoryPage.logout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User should be returned to the Login page after logout");
    }
}
