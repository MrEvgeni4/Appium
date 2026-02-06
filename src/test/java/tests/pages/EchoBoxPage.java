package tests.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EchoBoxPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By messageInputField = AppiumBy.accessibilityId("messageInput");
    private By saveButton = AppiumBy.accessibilityId("messageSaveBtn");

    private By savedMessage = By.id("com.appiumpro.the_app:id/savedMessage");

    private By savedMessageAlt = AppiumBy.androidUIAutomator(
            "new UiSelector().resourceId(\"savedMessage\")");

    public EchoBoxPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterMessage(String message) {
        WebElement field = wait.until(ExpectedConditions.presenceOfElementLocated(messageInputField));
        field.clear();
        field.sendKeys(message);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }

    public void saveMessage(String message) {
        enterMessage(message);
        clickSave();
    }

    public String getSavedMessage() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(savedMessage));
            return driver.findElement(savedMessage).getText();
        } catch (Exception e1) {
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(savedMessageAlt));
                return driver.findElement(savedMessageAlt).getText();
            } catch (Exception e2) {
                return "";
            }
        }
    }

    public boolean isSavedMessageDisplayed() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(savedMessage));
            return driver.findElement(savedMessage).isDisplayed();
        } catch (Exception e1) {
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(savedMessageAlt));
                return driver.findElement(savedMessageAlt).isDisplayed();
            } catch (Exception e2) {
                return false;
            }
        }
    }
}