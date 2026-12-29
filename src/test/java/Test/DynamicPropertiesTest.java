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
        // Open home page and navigate to Dynamic Properties section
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
        // Verify that the first button is disabled when page loads
        Assert.assertFalse(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
    }

    @Test(priority = 2)
    public void enableAfterButtonBecomesEnabledAfterFiveSeconds() {
        // Wait for button to become clickable, verify it is enabled and click it
        wait.until(ExpectedConditions.elementToBeClickable(dynamicPropertiesPage.getEnableAfterButton()));
        Assert.assertTrue(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
        dynamicPropertiesPage.clickOnEnableAfterButton();
    }

    @Test(priority = 3)
    public void colorChangeButtonDoesNotHaveDangerClassInitially() {
        // Verify button does not have red text class initially
        Assert.assertFalse(dynamicPropertiesPage.getColorChangeButton().getAttribute("class").contains("text-danger"));
    }

    @Test(priority = 4)
    public void colorChangeButtonChangesColorAfterFiveSeconds() {
        // Wait for button class to change and verify red text class is applied
        wait.until(ExpectedConditions.attributeContains(dynamicPropertiesPage.getColorChangeButton(), "class", "text-danger"));
        Assert.assertTrue(dynamicPropertiesPage.getColorChangeButton().getAttribute("class").contains("text-danger"));
    }

    @Test(priority = 5)
    public void visibleAfterButtonIsNotPresentInitially() {
        // Temporarily disable implicit wait to verify hidden button is not in DOM yet
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        Assert.assertEquals(driver.findElements(By.id("visibleAfter")).size(), 0);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 6)
    public void visibleAfterButtonBecomesVisibleAfterFiveSeconds() {
        // Wait for button to appear after 5 seconds and verify it is displayed
        wait.until(ExpectedConditions.visibilityOf(dynamicPropertiesPage.getVisibleAfterButton()));
        Assert.assertTrue(dynamicPropertiesPage.getVisibleAfterButton().isDisplayed());
    }


}
