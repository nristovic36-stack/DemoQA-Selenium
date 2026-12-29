package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ButtonsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Buttons");
        removeAds();
    }

    @Test(priority = 1)
    public void userCanDoubleClickButton() {
        buttonsPage.performDoubleClick();
        Assert.assertEquals(buttonsPage.getDoubleClickMessage().getText(), "You have done a double click");
    }

    @Test(priority = 2)
    public void userCanRightClickButton() {
        buttonsPage.performRightClick();
        Assert.assertEquals(buttonsPage.getRightClickMessage().getText(), "You have done a right click");
    }

    @Test(priority = 3)
    public void userCanDynamicClickButton() {
        buttonsPage.clickOnDynamicButton();
        Assert.assertEquals(buttonsPage.getDynamicClickMessage().getText(), "You have done a dynamic click");
    }
}
