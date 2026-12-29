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
        // Open home page and navigate to Radio Button section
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
        // Select Yes radio button and verify message
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertTrue(radioButtonPage.getSuccessMessage().isDisplayed());
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
    }

    @Test(priority = 2)
    public void userCanSelectImpressiveRadioButton() {
        // Select Impressive radio button and verify message
        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertTrue(radioButtonPage.getSuccessMessage().isDisplayed());
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");
    }

    @Test(priority = 3)
    public void userCanSwitchFromYesToImpressive() {
        // Select Yes first and then switch selection to Impressive
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");

        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");
    }

    @Test(priority = 4)
    public void userCanSwitchFromImpressiveToYes() {
        // Select Impressive first and then switch selection to Yes
        radioButtonPage.clickOnImpressiveRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Impressive");

        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
    }

    @Test(priority = 5)
    public void userCannotSelectNoRadioButton() {
        // Click disabled No radio button and verify it stays unselected
        radioButtonPage.clickOnNoRadioButton();
        Assert.assertFalse(radioButtonPage.getNoRadioInput().isSelected());
        Assert.assertEquals(driver.findElements(By.className("text-success")).size(), 0);
    }

    @Test(priority = 6)
    public void clickingNoDoesNotChangeExistingSelection() {
        // Select Yes, click disabled No button and verify Yes remains selected
        radioButtonPage.clickOnYesRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");

        radioButtonPage.clickOnNoRadioButton();
        Assert.assertEquals(radioButtonPage.successText(), "Yes");
        Assert.assertFalse(radioButtonPage.getNoRadioInput().isSelected());
    }


}
