package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ButtonsPage {

    WebDriver driver;

    public ButtonsPage(WebDriver driver) {
        this.driver = driver;
    }


    public WebElement getDoubleClickButton() {
        return driver.findElement(By.id("doubleClickBtn"));
    }

    public WebElement getRightClickButton() {
        return driver.findElement(By.id("rightClickBtn"));
    }

    public WebElement getDynamicClickButton() {
        return driver.findElement(By.xpath("//button[text()='Click Me']"));
    }

    public WebElement getDoubleClickMessage() {
        return driver.findElement(By.id("doubleClickMessage"));
    }

    public WebElement getRightClickMessage() {
        return driver.findElement(By.id("rightClickMessage"));
    }

    public WebElement getDynamicClickMessage() {
        return driver.findElement(By.id("dynamicClickMessage"));
    }

    //-----------------------

    public void performDoubleClick() {
        Actions actions = new Actions(driver);
        actions.doubleClick(getDoubleClickButton()).perform();
    }

    public void performRightClick() {
        Actions actions = new Actions(driver);
        actions.contextClick(getRightClickButton()).perform();
    }

    public void clickOnDynamicButton() {
        getDynamicClickButton().click();
    }


}
