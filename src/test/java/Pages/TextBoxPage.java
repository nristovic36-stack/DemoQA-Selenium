package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextBoxPage {

    WebDriver driver;

    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getFullNameField() {
        return driver.findElement(By.id("userName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getCurrentAddressField() {
        return driver.findElement(By.id("currentAddress"));
    }

    public WebElement getPermanentAddressField() {
        return driver.findElement(By.id("permanentAddress"));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }

    public WebElement getOutputBox() {
        return driver.findElement(By.id("output"));
    }

    //-----------------------

    // Input full name
    public void inputFullName(String fullName) {
        getFullNameField().clear();
        getFullNameField().sendKeys(fullName);
    }

    // Input email address
    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    // Input current address
    public void inputCurrentAddress(String address) {
        getCurrentAddressField().clear();
        getCurrentAddressField().sendKeys(address);
    }

    // Input permanent address
    public void inputPermanentAddress(String address) {
        getPermanentAddressField().clear();
        getPermanentAddressField().sendKeys(address);
    }

    // Scroll to submit button and click it
    public void clickOnSubmitButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getSubmitButton());
        getSubmitButton().click();
    }

    // Get submitted output text
    public String outputText() {
        return getOutputBox().getText();
    }








}
