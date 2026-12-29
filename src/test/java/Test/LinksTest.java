package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class LinksTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Links section
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Links");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void homeLinkOpensInNewTab() {
        // Click Home link, switch to new tab, verify URL and close it
        linksPage.clickOnHomeLink();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        Assert.assertEquals(tabs.size(), 2);

        driver.switchTo().window(tabs.get(1));
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/");

        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    @Test(priority = 2)
    public void homeLinkHasBlankTarget() {
        // Verify Home link has target _blank and proper href attribute
        Assert.assertEquals(linksPage.getHomeLink().getAttribute("target"), "_blank");
        Assert.assertEquals(linksPage.getHomeLink().getAttribute("href"), "https://demoqa.com/");
    }

    @Test(priority = 3)
    public void responseMessageIsNotDisplayedInitially() {
        // Verify API response message is not visible before clicking any link
        Assert.assertEquals(driver.findElements(By.id("linkResponse")).size(), 0);
    }

    @Test(priority = 4)
    public void userCanTriggerCreatedApiLink() {
        // Click Created API link and verify 201 Created response message
        linksPage.clickOnCreatedApiLink();

        Assert.assertTrue(linksPage.getLinkResponseMessage().isDisplayed());
        Assert.assertTrue(linksPage.responseText().contains("201"));
        Assert.assertTrue(linksPage.responseText().contains("Created"));
    }


}
