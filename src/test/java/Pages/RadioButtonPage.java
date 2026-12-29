package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RadioButtonPage {

    WebDriver driver;

    public RadioButtonPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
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

    // Click on Yes radio button
    public void clickOnYesRadioButton() {
        getYesRadioButton().click();
    }

    // Click on Impressive radio button
    public void clickOnImpressiveRadioButton() {
        getImpressiveRadioButton().click();
    }

    // Get selected radio button text
    public String successText() {
        return getSuccessMessage().getText();
    }

    // Click on disabled No radio button
    public void clickOnNoRadioButton() {
        getNoRadioLabel().click();
    }


}
