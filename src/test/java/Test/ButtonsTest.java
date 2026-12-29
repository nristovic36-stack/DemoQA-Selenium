package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Buttons section
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Buttons");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void userCanPerformDoubleClick() {
        // Perform double click and verify only double click message appears
        buttonsPage.performDoubleClick();

        Assert.assertTrue(buttonsPage.getDoubleClickMessage().isDisplayed());
        Assert.assertEquals(buttonsPage.getDoubleClickMessage().getText(), "You have done a double click");
        Assert.assertEquals(driver.findElements(By.id("rightClickMessage")).size(), 0);
        Assert.assertEquals(driver.findElements(By.id("dynamicClickMessage")).size(), 0);
    }

    @Test(priority = 2)
    public void userCanPerformRightClick() {
        // Perform right click and verify only right click message appears
        buttonsPage.performRightClick();

        Assert.assertTrue(buttonsPage.getRightClickMessage().isDisplayed());
        Assert.assertEquals(buttonsPage.getRightClickMessage().getText(), "You have done a right click");
        Assert.assertEquals(driver.findElements(By.id("doubleClickMessage")).size(), 0);
        Assert.assertEquals(driver.findElements(By.id("dynamicClickMessage")).size(), 0);
    }

    @Test(priority = 3)
    public void userCanPerformDynamicClick() {
        // Perform regular click on Click Me button and verify message
        buttonsPage.clickOnDynamicButton();

        Assert.assertTrue(buttonsPage.getDynamicClickMessage().isDisplayed());
        Assert.assertEquals(buttonsPage.getDynamicClickMessage().getText(), "You have done a dynamic click");
        Assert.assertEquals(driver.findElements(By.id("doubleClickMessage")).size(), 0);
        Assert.assertEquals(driver.findElements(By.id("rightClickMessage")).size(), 0);
    }

    @Test(priority = 4)
    public void singleClickDoesNotTriggerDoubleClickButton() {
        // Perform single click on Double Click Me button and verify no message appears
        buttonsPage.getDoubleClickButton().click();

        Assert.assertEquals(driver.findElements(By.id("doubleClickMessage")).size(), 0);
    }

    @Test(priority = 5)
    public void singleClickDoesNotTriggerRightClickButton() {
        // Perform single click on Right Click Me button and verify no message appears
        buttonsPage.getRightClickButton().click();

        Assert.assertEquals(driver.findElements(By.id("rightClickMessage")).size(), 0);
    }

    @Test(priority = 6)
    public void userCanPerformAllClicksInSequence() {
        // Perform all three clicks one after another and verify all messages
        buttonsPage.performDoubleClick();
        buttonsPage.performRightClick();
        buttonsPage.clickOnDynamicButton();

        Assert.assertTrue(buttonsPage.getDoubleClickMessage().isDisplayed());
        Assert.assertTrue(buttonsPage.getRightClickMessage().isDisplayed());
        Assert.assertTrue(buttonsPage.getDynamicClickMessage().isDisplayed());
    }


}
