package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class LinksTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Links");
        removeAds();
    }

    @Test(priority = 1)
    public void userCanOpenHomeLinkInNewTab() {
        scrollToElement(linksPage.getHomeLink());
        linksPage.clickOnHomeLink();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/");

        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    @Test(priority = 2)
    public void userCanClickCreatedApiLink() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("created")));
        scrollToElement(linksPage.getCreatedApiLink());
        linksPage.clickOnCreatedApiLink();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("linkResponse")));
        Assert.assertTrue(linksPage.responseText().contains("201"));
    }

}
