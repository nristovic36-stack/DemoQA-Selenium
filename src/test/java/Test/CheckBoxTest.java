package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckBoxTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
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

    // 1. Klikne i čekira samo Home
    @Test(priority = 1)
    public void userCanSelectHomeFolder() {
        checkBoxPage.clickOnCheckBoxByName("Home");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("home"));
    }

    // 2. Otvori Home i čekira Desktop
    @Test(priority = 2)
    public void userCanSelectDesktopFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Desktop");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("desktop"));
    }

    // 3. Otvori Home i čekira Documents
    @Test(priority = 3)
    public void userCanSelectDocumentsFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Documents");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("documents"));
    }

    // 4. Otvori Home -> Documents i čekira WorkSpace
    @Test(priority = 4)
    public void userCanSelectWorkSpaceFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnCheckBoxByName("WorkSpace");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("workspace"));
    }

    // 5. Otvori Home -> Documents i čekira Office
    @Test(priority = 5)
    public void userCanSelectOfficeFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnCheckBoxByName("Office");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("office"));
    }

    // 6. Otvori Home i čekira Downloads
    @Test(priority = 6)
    public void userCanSelectDownloadsFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnCheckBoxByName("Downloads");

        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());
        Assert.assertTrue(checkBoxPage.resultText().contains("downloads"));
    }

    // 7. Odštikliranje (Uncheck) - poruka rezultata treba da nestane
    @Test(priority = 7)
    public void userCanUncheckHomeFolder() {
        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertTrue(checkBoxPage.getResultMessage().isDisplayed());

        checkBoxPage.clickOnCheckBoxByName("Home");
        Assert.assertEquals(driver.findElements(org.openqa.selenium.By.id("result")).size(), 0);
    }

    // 8. Izbor samo jednog krajnjeg fajla (npr. React u WorkSpace-u)
    @Test(priority = 8)
    public void userCanSelectSingleLeafItem() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Documents");
        checkBoxPage.clickOnSwitcherByName("WorkSpace");
        checkBoxPage.clickOnCheckBoxByName("React");

        Assert.assertTrue(checkBoxPage.resultText().contains("react"));
        Assert.assertFalse(checkBoxPage.resultText().contains("angular"));
        Assert.assertFalse(checkBoxPage.resultText().contains("veu"));
    }

    // 9. Provera poluštrikliranog (indeterminate) stanja roditelja
    @Test(priority = 9)
    public void parentShowsIndeterminateStateWhenOneChildIsSelected() {
        checkBoxPage.clickOnSwitcherByName("Home");
        checkBoxPage.clickOnSwitcherByName("Desktop");
        checkBoxPage.clickOnCheckBoxByName("Notes");

        String homeCheckboxClass = checkBoxPage.getCheckBoxes().get(0).getAttribute("class");
        Assert.assertTrue(homeCheckboxClass.contains("rc-tree-checkbox-indeterminate"));
    }

    // 10. Zatvaranje (Collapse) otvorenog foldera
    @Test(priority = 10)
    public void userCanCollapseOpenedFolder() {
        checkBoxPage.clickOnSwitcherByName("Home");
        Assert.assertTrue(checkBoxPage.getTreeTitles().size() > 1);

        checkBoxPage.clickOnSwitcherByName("Home");
        Assert.assertEquals(checkBoxPage.getTreeTitles().size(), 1);
    }


}
