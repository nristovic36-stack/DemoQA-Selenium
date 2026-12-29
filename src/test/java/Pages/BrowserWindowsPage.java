package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrowserWindowsPage {

    WebDriver driver;

    public BrowserWindowsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getNewTabButton() {
        return driver.findElement(By.id("tabButton"));
    }

    public WebElement getNewWindowButton() {
        return driver.findElement(By.id("windowButton"));
    }

    public WebElement getNewWindowMessageButton() {
        return driver.findElement(By.id("messageWindowButton"));
    }

    public WebElement getSampleHeading() {
        return driver.findElement(By.id("sampleHeading"));
    }

    //-----------------------

    // Click on New Tab button
    public void clickOnNewTabButton() {
        getNewTabButton().click();
    }

    // Click on New Window button
    public void clickOnNewWindowButton() {
        getNewWindowButton().click();
    }

    // Click on New Window Message button
    public void clickOnNewWindowMessageButton() {
        getNewWindowMessageButton().click();
    }

    // Get heading text from the new window or tab
    public String sampleHeadingText() {
        return getSampleHeading().getText();
    }


}
