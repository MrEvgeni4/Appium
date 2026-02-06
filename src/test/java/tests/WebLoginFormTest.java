package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.base.BaseMobileWebTest;
import tests.pages.web.LoginFormPage;
import tests.pages.web.LoginSuccessPage;

import static org.testng.Assert.*;

public class WebLoginFormTest extends BaseMobileWebTest {

    private LoginFormPage page;

    @BeforeMethod
    public void openLoginForm() {
        page = new LoginFormPage(driver, baseUrl).open();
    }

    @Test(priority = 1, description = "The page title should be 'Login form'")
    public void titleShouldBeLoginForm() {
        assertEquals(page.titleLoginText(), "Login form");
        System.out.println("The page title is correct: Login form");
    }

    @Test(priority = 2, description = "The password field must have type='password'")
    public void passwordFieldShouldHaveTypePassword() {
        assertEquals(page.passwordType(), "password");
        System.out.println("The password field is of type password");
    }

    @Test(priority = 3, description = "The submit button must have type='submit'")
    public void submitButtonShouldHaveTypeSubmit() {
        assertEquals(page.submitType(), "submit");
        System.out.println("The submit button is of the submit type");
    }

    @Test(priority = 4, description = "Successful login with valid credentials")
    public void validCredentialsShouldNavigateToSuccessPage() {
        LoginSuccessPage success = page.loginValid(appLogin(), appPassword());

        assertEquals(success.titleSuccessText(), "Login form");
        assertTrue(success.successText().contains("Login successful"));

        System.out.println("Successful login — you have been redirected to the success page");
    }

    @Test(priority = 5, description = "Invalid credentials should show an error message")
    public void invalidCredentialsShouldShowInvalidMessage() {
        page.loginInvalid("test", "test");

        assertFalse(driver.getCurrentUrl().contains("login-sucess.html"));
        assertEquals(page.invalidText(), "Invalid credentials");

        System.out.println("Invalid login — 'Invalid credentials' is displayed");
    }
}
