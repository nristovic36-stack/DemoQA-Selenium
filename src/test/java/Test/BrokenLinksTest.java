package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BrokenLinksTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Broken Links - Images");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void validImageIsDisplayedProperly() {
        scrollToElement(brokenLinksPage.getValidImage());
        Assert.assertFalse(brokenLinksPage.getValidImage().getAttribute("src").isEmpty());
        Assert.assertNotEquals(
                brokenLinksPage.getValidImage().getAttribute("src"),
                brokenLinksPage.getBrokenImage().getAttribute("src")
        );
    }


    @Test(priority = 2)
    public void brokenImageHasZeroWidth() {
        Assert.assertEquals(brokenLinksPage.getBrokenImage().getAttribute("naturalWidth"), "0");
    }

    @Test(priority = 3)
    public void userCanClickValidLink() {
        scrollToElement(brokenLinksPage.getValidLink());
        brokenLinksPage.clickOnValidLink();

        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/");
    }


    @Test(priority = 4)
    public void userCanClickBrokenLink() {
        scrollToElement(brokenLinksPage.getBrokenLink());
        brokenLinksPage.clickOnBrokenLink();

        Assert.assertTrue(driver.getCurrentUrl().contains("status_codes/500"));
    }

}

