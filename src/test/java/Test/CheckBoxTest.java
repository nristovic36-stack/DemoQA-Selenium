package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Check Box section
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Check Box");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void userCanSelectHomeFolder() {
        // Select Home checkbox and verify result message
        checkBoxPage.clickOnCheckBoxByName("Home");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("home"));
    }

    @Test(priority = 2)
    public void userCanSelectDesktopFolder() {
        // Expand Home folder, select Desktop and verify result
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Desktop");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("desktop"));
    }

    @Test(priority = 3)
    public void userCanSelectDocumentsFolder() {
        // Expand Home folder, select Documents and verify result
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Documents");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("documents"));
    }

    @Test(priority = 4)
    public void userCanSelectWorkSpaceFolder() {
        // Expand Home and Documents folders, then select WorkSpace
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnCheckBoxByName("WorkSpace");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("workspace"));
    }

    @Test(priority = 5)
    public void userCanSelectOfficeFolder() {
        // Expand Home and Documents folders, then select Office
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnCheckBoxByName("Office");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("office"));
    }

    @Test(priority = 6)
    public void userCanSelectDownloadsFolder() {
        // Expand Home folder, select Downloads and verify result
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Downloads");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("downloads"));
    }

    @Test(priority = 7)
    public void userCanUncheckHomeFolder() {
        // Select Home checkbox and then uncheck it to verify result disappears
        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());

        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertEquals(driver.findElements(By.id("result")).size(), 0);
    }

    @Test(priority = 8)
    public void userCanSelectSingleLeafItem() {
        // Expand folders down to WorkSpace and select only React item
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnSwitcherByName("WorkSpace");
        checkBoxPage.clickOnCheckBoxByName("React");

        Assert.assertTrue(checkBoxPage.resultText().contains("react"));
        Assert.assertFalse(checkBoxPage.resultText().contains("angular"));
        Assert.assertFalse(checkBoxPage.resultText().contains("veu"));
    }

    @Test(priority = 9)
    public void parentShowsIndeterminateStateWhenOneChildIsSelected() {
        // Select one child item and verify Home checkbox shows partial selection
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Desktop");
        checkBoxPage.clickOnCheckBoxByName("Notes");

        String homeCheckboxClass = checkBoxPage.getCheckBoxes().get(0).getAttribute("class");
        Assert.assertTrue(homeCheckboxClass.contains("rc-tree-checkbox-indeterminate"));
    }

    @Test(priority = 10)
    public void userCanCollapseOpenedFolder() {
        // Expand Home folder and then collapse it back
        checkBoxPage.clickOnSwitcherByName("Home");
        Assert.assertTrue(checkBoxPage.getTreeTitles().size() > 1);

        checkBoxPage.clickOnSwitcherByName("Home");
        Assert.assertEquals(checkBoxPage.getTreeTitles().size(), 1);
    }


}
