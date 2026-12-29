package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DynamicPropertiesPage {

    WebDriver driver;

    public DynamicPropertiesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getEnableAfterButton() {
        return driver.findElement(By.id("enableAfter"));
    }

    public WebElement getColorChangeButton() {
        return driver.findElement(By.id("colorChange"));
    }

    public WebElement getVisibleAfterButton() {
        return driver.findElement(By.id("visibleAfter"));
    }

    //-----------------------

    // Click on the button after it becomes enabled
    public void clickOnEnableAfterButton() {
        getEnableAfterButton().click();
    }



}
