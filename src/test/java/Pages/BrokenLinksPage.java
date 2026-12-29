package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrokenLinksPage {

    WebDriver driver;

    public BrokenLinksPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getValidImage() {
        return driver.findElement(By.xpath("//p[text()='Valid image']/following-sibling::img[1]"));
    }

    public WebElement getBrokenImage() {
        return driver.findElement(By.xpath("//p[text()='Broken image']/following-sibling::img[1]"));
    }

    public WebElement getValidLink() {
        return driver.findElement(By.linkText("Click Here for Valid Link"));
    }

    public WebElement getBrokenLink() {
        return driver.findElement(By.linkText("Click Here for Broken Link"));
    }

    //-----------------------

    // Click on the valid link
    public void clickOnValidLink() {
        getValidLink().click();
    }

    // Click on the broken link
    public void clickOnBrokenLink() {
        getBrokenLink().click();
    }

}
