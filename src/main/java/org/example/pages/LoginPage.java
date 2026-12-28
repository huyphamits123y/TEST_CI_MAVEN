package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object representing the SauceDemo login page (https://www.saucedemo.com/).
 */
public class LoginPage extends BasePage {

    public static final String URL = "https://www.saucedemo.com/";

    private static final By USERNAME_INPUT = By.cssSelector("[data-test='username']");
    private static final By PASSWORD_INPUT = By.cssSelector("[data-test='password']");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-button']");
    private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
    private static final By ERROR_CLOSE_BUTTON = By.cssSelector("[data-test='error-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigates directly to the SauceDemo login page.
     */
    public LoginPage open() {
        driver.get(URL);
        waitForVisibility(USERNAME_INPUT);
        return this;
    }

    public LoginPage enterUsername(String username) {
        type(USERNAME_INPUT, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_INPUT, password);
        return this;
    }

    public void clickLogin() {
        click(LOGIN_BUTTON);
    }

    /**
     * Performs login expecting navigation to the Inventory page.
     */
    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return new InventoryPage(driver);
    }

    /**
     * Performs login expecting an error on the Login page.
     */
    public LoginPage loginExpectingError(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        return this;
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public LoginPage dismissError() {
        click(ERROR_CLOSE_BUTTON);
        return this;
    }

    public boolean isOnLoginPage() {
        return isDisplayed(LOGIN_BUTTON);
    }
}
