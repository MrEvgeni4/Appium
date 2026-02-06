package tests;

import tests.base.BaseTest;
import tests.pages.EchoBoxPage;
import tests.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class EchoBoxTest extends BaseTest {

    private MainPage mainPage;
    private EchoBoxPage echoBoxPage;

    @BeforeMethod
    public void setUpPages() {
        mainPage = new MainPage(driver);
        mainPage.clickEchoBox();
        waitFor(1);
        echoBoxPage = new EchoBoxPage(driver);
    }

    @Test(priority = 1, description = "Saving a message in the Echo Box")
    public void testSaveMessage() {
        String testMessage = "Hello, Appium!";

        echoBoxPage.saveMessage(testMessage);
        waitFor(2);

        Assert.assertTrue(echoBoxPage.isSavedMessageDisplayed(),
                "The saved message is not displayed");

        String savedMessage = echoBoxPage.getSavedMessage();
        Assert.assertEquals(savedMessage, testMessage,
                "The saved message does not match the entered one");

        System.out.println("The message was saved successfully: " + testMessage);
    }

    @Test(priority = 2, description = "Saving a long message")
    public void testSaveLongMessage() {
        String longMessage = "This is a very long message to test the operation of the Echo Box. " +
                "with a lot of text. We check that the application " +
                "handles long strings correctly";

        echoBoxPage.saveMessage(longMessage);
        waitFor(2);

        Assert.assertTrue(echoBoxPage.isSavedMessageDisplayed(),
                "The long message was not saved");

        System.out.println("Long message saved successfully");
    }

    @Test(priority = 3, description = "Saving a message with special characters")
    public void testSaveMessageWithSpecialCharacters() {
        String specialMessage = "Test!@#$%^&*()_+-=[]{}|;':,.<>?";

        echoBoxPage.saveMessage(specialMessage);
        waitFor(2);

        Assert.assertTrue(echoBoxPage.isSavedMessageDisplayed(),
                "The message with the special characters was not saved");

        System.out.println("The message with special characters has been successfully saved");
    }

    @Test(priority = 4, description = "Saving an empty message")
    public void testSaveEmptyMessage() {
        echoBoxPage.saveMessage("");
        waitFor(2);

        System.out.println("The empty message has been processed");
    }
}