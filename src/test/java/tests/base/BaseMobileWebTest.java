package tests.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseMobileWebTest {

    protected AndroidDriver driver;

    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    protected final String baseUrl = System.getProperty(
            "base.url",
            System.getenv().getOrDefault("BASE_URL", "https://bonigarcia.dev/selenium-webdriver-java"));

    protected String appLogin() {
        return required("app.login", "APP_LOGIN");
    }

    protected String appPassword() {
        return required("app.password", "APP_PASSWORD");
    }

    private static String required(String sysKey, String envKey) {
        String v = System.getProperty(sysKey);
        if (v == null || v.isBlank()) v = System.getenv(envKey);
        if (v == null || v.isBlank()) {
            throw new IllegalStateException(
                    "Not specified " + sysKey + ". Pass it on -D" + sysKey + "=... or set an environment variable " + envKey
            );
        }
        return v;
    }

    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("Android Emulator");
        options.setUdid("emulator-5554");

        options.withBrowserName("Chrome");

        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(300));

        options.setCapability("appium:chromedriverAutodownload", true);

        driver = new AndroidDriver(new URL(APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
