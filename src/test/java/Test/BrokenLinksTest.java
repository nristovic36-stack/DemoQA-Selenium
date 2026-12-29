package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BrokenLinksTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Broken Links - Images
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
        // Scroll to valid image and verify its src attribute
        scrollToElement(brokenLinksPage.getValidImage());
        Assert.assertFalse(brokenLinksPage.getValidImage().getAttribute("src").isEmpty());
        Assert.assertNotEquals(
                brokenLinksPage.getValidImage().getAttribute("src"),
                brokenLinksPage.getBrokenImage().getAttribute("src")
        );
    }

    @Test(priority = 2)
    public void brokenImageHasZeroWidth() {
        // Verify that broken image has naturalWidth equal to 0
        Assert.assertEquals(brokenLinksPage.getBrokenImage().getAttribute("naturalWidth"), "0");
    }

    @Test(priority = 3)
    public void userCanClickValidLink() {
        // Scroll to valid link, click it and verify URL
        scrollToElement(brokenLinksPage.getValidLink());
        brokenLinksPage.clickOnValidLink();

        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/");
    }

    @Test(priority = 4)
    public void userCanClickBrokenLink() {
        // Scroll to broken link, click it and verify 500 status code in URL
        scrollToElement(brokenLinksPage.getBrokenLink());
        brokenLinksPage.clickOnBrokenLink();

        Assert.assertTrue(driver.getCurrentUrl().contains("status_codes/500"));
    }

}
