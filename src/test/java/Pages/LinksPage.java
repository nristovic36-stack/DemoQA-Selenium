package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LinksPage {

    WebDriver driver;

    public LinksPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getHomeLink() {
        return driver.findElement(By.id("simpleLink"));
    }

    public WebElement getCreatedApiLink() {
        return driver.findElement(By.id("created"));
    }

    public WebElement getLinkResponseMessage() {
        return driver.findElement(By.id("linkResponse"));
    }

    //-----------------------

    // Click on Home link that opens in a new tab
    public void clickOnHomeLink() {
        getHomeLink().click();
    }

    // Click on Created API link
    public void clickOnCreatedApiLink() {
        getCreatedApiLink().click();
    }

    // Get API response message text
    public String responseText() {
        return getLinkResponseMessage().getText();
    }


}
