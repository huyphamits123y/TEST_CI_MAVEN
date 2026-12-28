package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the SauceDemo inventory (products) page after login.
 */
public class InventoryPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector("[data-test='title']");
    private static final By INVENTORY_CONTAINER = By.cssSelector("[data-test='inventory-container']");
    private static final By BURGER_MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.cssSelector("[data-test='logout-sidebar-link']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(INVENTORY_CONTAINER)
                && getCurrentUrl().contains("/inventory.html");
    }

    public String getPageTitle() {
        return getText(PAGE_TITLE);
    }

    public LoginPage logout() {
        click(BURGER_MENU_BUTTON);
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}
