package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DynamicPropertiesTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        removeAds();
        sidebarPage.clickOnMenuItem("Dynamic Properties");
        removeAds();
    }

    @Test(priority = 1)
    public void buttonBecomesEnabledAfterFiveSeconds() {
        Assert.assertFalse(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
        wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
        Assert.assertTrue(dynamicPropertiesPage.getEnableAfterButton().isEnabled());
    }

    @Test(priority = 2)
    public void buttonChangesColorAfterFiveSeconds() {
        String initialColor = dynamicPropertiesPage.getColorChangeButton().getCssValue("color");
        wait.until(ExpectedConditions.attributeContains(By.id("colorChange"), "class", "text-danger"));
        String updatedColor = dynamicPropertiesPage.getColorChangeButton().getCssValue("color");
        Assert.assertNotEquals(updatedColor, initialColor);
    }

    @Test(priority = 3)
    public void buttonBecomesVisibleAfterFiveSeconds() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
        Assert.assertTrue(dynamicPropertiesPage.getVisibleAfterButton().isDisplayed());
    }
}
