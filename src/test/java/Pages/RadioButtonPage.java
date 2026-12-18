package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RadioButtonPage {

    WebDriver driver;
    WebElement yesRadioButton;
    WebElement impressiveRadioButton;
    WebElement noRadioInput;
    WebElement successMessage;

    public RadioButtonPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getYesRadioButton() {
        return driver.findElement(By.cssSelector("label[for='yesRadio']"));
    }

    public WebElement getImpressiveRadioButton() {
        return driver.findElement(By.cssSelector("label[for='impressiveRadio']"));
    }

    public WebElement getNoRadioInput() {
        return driver.findElement(By.id("noRadio"));
    }

    public WebElement getSuccessMessage() {
        return driver.findElement(By.className("text-success"));
    }

    public WebElement getNoRadioLabel() {
        return driver.findElement(By.cssSelector("label[for='noRadio']"));
    }

    //-----------------------

    public void clickOnYesRadioButton() {
        getYesRadioButton().click();
    }

    public void clickOnImpressiveRadioButton() {
        getImpressiveRadioButton().click();
    }

    public String successText() {
        return getSuccessMessage().getText();
    }

    public void clickOnNoRadioButton() {
        getNoRadioLabel().click();
    }
}
