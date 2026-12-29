package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BrokenLinksTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        removeAds();
        sidebarPage.clickOnMenuItem("Broken Links - Images");
        removeAds();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Click Here for Valid Link")));
    }

    @Test(priority = 1)
    public void validImageIsDisplayedProperly() {
        Assert.assertTrue(brokenLinksPage.getValidImage().isDisplayed());
        Assert.assertTrue(brokenLinksPage.getValidImage().getAttribute("src").contains("Toolsqa.jpg"));
    }

    @Test(priority = 2)
    public void brokenImageIsDisplayed() {
        Assert.assertTrue(brokenLinksPage.getBrokenImage().isDisplayed());
        Assert.assertTrue(brokenLinksPage.getBrokenImage().getAttribute("src").contains("Toolsqa_1.jpg"));
    }

    @Test(priority = 3)
    public void userCanClickValidLink() {
        brokenLinksPage.clickOnValidLink();
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/");
    }


    @Test(priority = 4)
    public void userCanClickBrokenLink() {
        brokenLinksPage.clickOnBrokenLink();
        Assert.assertTrue(driver.getCurrentUrl().contains("status_codes/500"));
    }
}
