package pages;

import bots.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage {
    // locators
    private final By userName = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    // Variables
    protected WebDriver driver;
    protected ActionsBot actionsBot;

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actionsBot = new ActionsBot(driver);
    }

    // actions
    public LoginPage login(String username, String pass) {
        actionsBot.typing(userName, username);
        actionsBot.typing(password, pass);
        actionsBot.click(loginButton);
        return this;
    }

    // validation
    public HomePage isLoggedIn(String expectedURL) {
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
        return new HomePage(driver);
    }
}
