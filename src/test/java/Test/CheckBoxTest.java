package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Check Box");
        removeAds();
    }

    @Test(priority = 1)
    public void userCanSelectHomeCheckBox() {
        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertTrue(checkBoxPage.resultText().contains("home"));
    }

    @Test(priority = 2)
    public void userCanExpandFolderAndSelectSpecificItem() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Desktop");
        checkBoxPage.clickOnCheckBoxByName("Notes");
        Assert.assertTrue(checkBoxPage.resultText().contains("notes"));
    }

    @Test(priority = 3)
    public void userCanUncheckSelectedCheckBox() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertTrue(checkBoxPage.resultText().contains("desktop"));

        checkBoxPage.clickOnCheckBoxByName("Desktop");
        Assert.assertFalse(checkBoxPage.resultText().contains("desktop"));
    }
}
