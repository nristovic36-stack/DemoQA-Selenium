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
        Assert.assertEquals(linksPage.getHomeLink().getAttribute("target"), "_blank");
        Assert.assertEquals(linksPage.getHomeLink().getAttribute("href"), "https://demoqa.com/");
    }

    @Test(priority = 3)
    public void responseMessageIsNotDisplayedInitially() {
        Assert.assertEquals(driver.findElements(By.id("linkResponse")).size(), 0);
    }

    @Test(priority = 4)
    public void userCanTriggerCreatedApiLink() {
        linksPage.clickOnCreatedApiLink();

        Assert.assertTrue(linksPage.getLinkResponseMessage().isDisplayed());
        Assert.assertTrue(linksPage.responseText().contains("201"));
        Assert.assertTrue(linksPage.responseText().contains("Created"));
    }

}

