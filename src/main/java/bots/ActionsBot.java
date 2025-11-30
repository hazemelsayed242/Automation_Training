package bots;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsBot {
    protected WebDriver driver;
    protected WaitBot waitbot;

    public ActionsBot(WebDriver driver) {
        this.driver = driver;
        this.waitbot = new WaitBot(driver);
    }

    // Clicking
    public void click(By locator) {
        waitbot.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                new Actions(d).scrollToElement(element);
                element.click();
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    //Typing
    public void typing(By locator, String text) {
        waitbot.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                new Actions(d).scrollToElement(element);
                element.clear();
                element.sendKeys(text);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }

    //Getting Text
    public String getText(By locator) {
        return waitbot.fluentWait().until(d -> {
            try {
                WebElement element = d.findElement(locator);
                new Actions(d).scrollToElement(element);
                String msg = element.getText();
                return !msg.isEmpty() ? msg : null;
            } catch (Exception e) {
                return null;
            }
        });
    }
}
