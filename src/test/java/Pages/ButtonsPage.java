package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ButtonsPage {

    WebDriver driver;
    WebElement doubleClickButton;
    WebElement rightClickButton;
    WebElement dynamicClickButton;
    WebElement doubleClickMessage;
    WebElement rightClickMessage;
    WebElement dynamicClickMessage;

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
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].dispatchEvent(new MouseEvent('dblclick', { bubbles: true }));", getDoubleClickButton());
    }

    public void performRightClick() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].dispatchEvent(new MouseEvent('contextmenu', { bubbles: true }));", getRightClickButton());
    }

    public void clickOnDynamicButton() {
        getDynamicClickButton().click();
    }

}
