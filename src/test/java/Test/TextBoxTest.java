package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    String fullName, validEmail, invalidEmail, currentAddress, permanentAddress;

    @BeforeMethod
    public void pageSetUp() {
        // Open home page, navigate to Text Box and initialize test data
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Text Box");
        removeAds();

        fullName = "Marko Markovic";
        validEmail = "marko@example.com";
        invalidEmail = "https://example.com";
        currentAddress = "Bulevar Oslobodjenja 10";
        permanentAddress = "Kralja Petra 5";
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void userCanSubmitValidTextBoxForm() {
        // Fill out all fields, submit form and verify output box
        textBoxPage.inputFullName(fullName);
        textBoxPage.inputEmail(validEmail);
        textBoxPage.inputCurrentAddress(currentAddress);
        textBoxPage.inputPermanentAddress(permanentAddress);
        textBoxPage.clickOnSubmitButton();

        Assert.assertTrue(textBoxPage.getOutputBox().isDisplayed());
        Assert.assertTrue(textBoxPage.outputText().contains(fullName));
        Assert.assertTrue(textBoxPage.outputText().contains(validEmail));
    }

    @Test(priority = 2)
    public void userCannotSubmitInvalidEmail() {
        // Enter invalid email format and verify field error class is applied
        textBoxPage.inputFullName(fullName);
        textBoxPage.inputEmail(invalidEmail);
        textBoxPage.clickOnSubmitButton();

        Assert.assertTrue(textBoxPage.getEmailField().getAttribute("class").contains("field-error"));
    }


}
