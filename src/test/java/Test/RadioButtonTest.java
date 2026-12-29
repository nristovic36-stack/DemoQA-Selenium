package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioButtonTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Radio Button");
        removeAds();
    }

    @Test(priority = 1)
    public void userCanSelectYesRadioButton() {
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertTrue(radioButtonPage.getSuccessMessage().isDisplayed());
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
    }

    @Test(priority = 2)
    public void userCanSelectImpressiveRadioButton() {
        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertTrue(radioButtonPage.getSuccessMessage().isDisplayed());
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");
    }

    @Test(priority = 3)
    public void userCannotSelectNoRadioButton() {
        radioButtonPage.clickOnNoRadioButton();
        Assert.assertFalse(radioButtonPage.getNoRadioInput().isSelected());
    }
}
