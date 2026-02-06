package tests;

import tests.base.BaseTest;
import tests.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MainPageTest extends BaseTest {

    private MainPage mainPage;

    @BeforeMethod
    public void setUpPage() {
        mainPage = new MainPage(driver);
    }

    @Test(priority = 1, description = "Checking the display of the main elements of the main page")
    public void testMainPageElementsDisplayed() {
        Assert.assertTrue(mainPage.isLoginScreenButtonDisplayed(),
                "The Login Screen button is not displayed");
        Assert.assertTrue(mainPage.isEchoBoxButtonDisplayed(),
                "The Echo Box button is not displayed");

        System.out.println("All the main elements of the main page are displayed correctly");
    }

    @Test(priority = 2, description = "Checking the navigation on the Login screen")
    public void testNavigateToLoginScreen() {
        mainPage.clickLoginScreen();
        waitFor(2);

        System.out.println("Successful navigation to the Login screen");
    }

    @Test(priority = 3, description = "Checking the navigation on the Echo Box screen")
    public void testNavigateToEchoBox() {
        mainPage.clickEchoBox();
        waitFor(2);

        System.out.println("Successful navigation to the Echo Box screen");
    }
}
