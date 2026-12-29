package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxTest extends BaseTest {

    String fullName, validEmail, invalidEmail, currentAddress, permanentAddress;

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Text Box");
        removeAds();

        fullName = faker.name().fullName();
        validEmail = faker.internet().emailAddress();
        invalidEmail = "https://gmail.com";
        currentAddress = faker.address().streetAddress();
        permanentAddress = faker.address().fullAddress();
    }

    @Test(priority = 1)
    public void userCanSubmitValidTextBoxForm() {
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
        textBoxPage.inputFullName(fullName);
        textBoxPage.inputEmail(invalidEmail);
        textBoxPage.clickOnSubmitButton();

        Assert.assertTrue(textBoxPage.getEmailField().getAttribute("class").contains("field-error"));
    }
}
