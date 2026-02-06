package tests.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By loginScreenButton = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Login Screen\")");

    private By echoBoxButton = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"Echo Box\")");

    private By listDemoButton = AppiumBy.androidUIAutomator(
            "new UiSelector().text(\"List Demo\")");

    public MainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLoginScreen() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(loginScreenButton));
        element.click();
    }

    public void clickEchoBox() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(echoBoxButton));
        element.click();
    }

    public void clickListDemo() {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(listDemoButton));
        element.click();
    }

    public boolean isLoginScreenButtonDisplayed() {
        try {
            return driver.findElement(loginScreenButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEchoBoxButtonDisplayed() {
        try {
            return driver.findElement(echoBoxButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}