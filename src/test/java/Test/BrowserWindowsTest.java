package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class BrowserWindowsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Browser Windows
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Alerts, Frame & Windows");
        sidebarPage.clickOnMenuItem("Browser Windows");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void userCanOpenNewTab() {
        // Click button to open a new tab
        browserWindowsPage.clickOnNewTabButton();

        // Switch focus to the newly opened tab
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));

        // Verify URL and heading text on the new tab
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/sample");
        Assert.assertEquals(browserWindowsPage.sampleHeadingText(), "This is a sample page");

        // Close the new tab and switch back to the main tab
        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    @Test(priority = 2)
    public void userCanOpenNewWindow() {
        // Click button to open a new browser window
        browserWindowsPage.clickOnNewWindowButton();

        // Switch focus to the newly opened window
        ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(windows.get(1));

        // Verify URL and heading text in the new window
        Assert.assertEquals(driver.getCurrentUrl(), "https://demoqa.com/sample");
        Assert.assertEquals(browserWindowsPage.sampleHeadingText(), "This is a sample page");

        // Close the new window and switch back to the main window
        driver.close();
        driver.switchTo().window(windows.get(0));
    }




}
