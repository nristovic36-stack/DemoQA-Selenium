package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RadioButtonTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Radio Button");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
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
    public void userCanSwitchFromYesToImpressive() {
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");

        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");
    }

    @Test(priority = 4)
    public void userCanSwitchFromImpressiveToYes() {
        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");

        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
    }

    @Test(priority = 5)
    public void userCannotSelectNoRadioButton() {
        radioButtonPage.clickOnNoRadioButton();
        Assert.assertFalse(radioButtonPage.getNoRadioInput().isSelected());
        Assert.assertEquals(driver.findElements(By.className("text-success")).size(), 0);
    }

    @Test(priority = 6)
    public void clickingNoDoesNotChangeExistingSelection() {
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");

        radioButtonPage.clickOnNoRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
        Assert.assertFalse(radioButtonPage.getNoRadioInput().isSelected());
    }

}
