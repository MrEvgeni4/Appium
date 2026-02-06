package tests;

import tests.base.BaseTest;
import tests.pages.LoginPage;
import tests.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpPages() {
        mainPage = new MainPage(driver);
        mainPage.clickLoginScreen();
        waitFor(1);
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Successful login with correct data")
    public void testSuccessfulLogin() {
        String username = "alice";
        String password = "mypassword";

        loginPage.login(username, password);
        waitFor(2);

        Assert.assertTrue(loginPage.isSuccessMessageDisplayed(),
                "The successful login message is not displayed");

        String successMessage = loginPage.getSuccessMessage();
        Assert.assertTrue(successMessage.contains("You are logged in as"),
                "The text of the successful message is incorrect. Received: " + successMessage);

        System.out.println("Successful login with correct data");
    }

    @Test(priority = 2, description = "Unsuccessful login with invalid username")
    public void testFailedLoginWithInvalidUsername() {
        String username = "invaliduser";
        String password = "mypassword";

        loginPage.login(username, password);
        waitFor(2);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "The error message is not displayed");

        String errorMessage = loginPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("invalid"),
                "The text of the error message is incorrect");

        System.out.println("Correct handling of an incorrect username");
    }

    @Test(priority = 3, description = "Unsuccessful login with incorrect password")
    public void testFailedLoginWithInvalidPassword() {
        String username = "alice";
        String password = "wrongpassword";

        loginPage.login(username, password);
        waitFor(2);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "The error message is not displayed");

        System.out.println("Correct handling of an incorrect password");
    }

    @Test(priority = 4, description = "Login with empty fields")
    public void testLoginWithEmptyFields() {
        loginPage.login("", "");
        waitFor(2);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "The error message is not displayed if the fields are empty.");

        System.out.println("Correct processing of empty fields");
    }
}