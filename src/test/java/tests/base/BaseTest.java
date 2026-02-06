package tests.base;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    protected AndroidDriver driver;
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";
    private static final String APK_URL = "https://github.com/appium-pro/TheApp/releases/download/v1.12.0/TheApp.apk";

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");
        options.setUdid("emulator-5554");
        options.setApp(APK_URL);
        options.setAutoGrantPermissions(true);
        options.setNoReset(false);
        options.setFullReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void navigateToMainScreen() {
        try {
            for (int i = 0; i < 3; i++) {
                try {
                    By navigateUpButton = AppiumBy.accessibilityId("Navigate Up");
                    if (driver.findElements(navigateUpButton).size() > 0) {
                        driver.findElement(navigateUpButton).click();
                        Thread.sleep(500);
                    } else {
                        break;
                    }
                } catch (Exception e) {
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("Couldn't return to the home screen: " + e.getMessage());
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}