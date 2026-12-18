package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LinksPage {

    WebDriver driver;
    WebElement homeLink;
    WebElement createdApiLink;
    WebElement linkResponseMessage;

    public LinksPage(WebDriver driver) {
        this.driver = driver;
    }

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

    public void clickOnHomeLink() {
        getHomeLink().click();
    }

    public void clickOnCreatedApiLink() {
        getCreatedApiLink().click();
    }

    public String responseText() {
        return getLinkResponseMessage().getText();
    }

}
