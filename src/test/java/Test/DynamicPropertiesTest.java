package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class DynamicPropertiesTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Dynamic Properties");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void enableAfterButtonIsDisabledInitially() {
        Assert.assertFalse(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
    }

    @Test(priority = 2)
    public void enableAfterButtonBecomesEnabledAfterFiveSeconds() {
        wait.until(ExpectedConditions.elementToBeClickable(dynamicPropertiesPage.getEnableAfterButton()));
        Assert.assertTrue(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", dynamicPropertiesPage.getEnableAfterButton());
    }


    @Test(priority = 3)
    public void colorChangeButtonDoesNotHaveDangerClassInitially() {
        Assert.assertFalse(dynamicPropertiesPage.getColorChangeButton().getAttribute("class").contains("text-danger"));
    }

    @Test(priority = 4)
    public void colorChangeButtonChangesColorAfterFiveSeconds() {
        wait.until(ExpectedConditions.attributeContains(dynamicPropertiesPage.getColorChangeButton(), "class", "text-danger"));
        Assert.assertTrue(dynamicPropertiesPage.getColorChangeButton().getAttribute("class").contains("text-danger"));
    }

    @Test(priority = 5)
    public void visibleAfterButtonIsNotPresentInitially() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        Assert.assertEquals(driver.findElements(By.id("visibleAfter")).size(), 0);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 6)
    public void visibleAfterButtonBecomesVisibleAfterFiveSeconds() {
        wait.until(ExpectedConditions.visibilityOf(dynamicPropertiesPage.getVisibleAfterButton()));
        Assert.assertTrue(dynamicPropertiesPage.getVisibleAfterButton().isDisplayed());
    }

}
