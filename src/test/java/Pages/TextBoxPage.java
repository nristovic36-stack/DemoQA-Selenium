package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TextBoxPage {

    WebDriver driver;
    WebElement fullNameField;
    WebElement emailField;
    WebElement currentAddressField;
    WebElement permanentAddressField;
    WebElement submitButton;
    WebElement outputBox;

    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
    }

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

    public void inputFullName(String fullName) {
        getFullNameField().clear();
        getFullNameField().sendKeys(fullName);
    }

    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    public void inputCurrentAddress(String address) {
        getCurrentAddressField().clear();
        getCurrentAddressField().sendKeys(address);
    }

    public void inputPermanentAddress(String address) {
        getPermanentAddressField().clear();
        getPermanentAddressField().sendKeys(address);
    }

    public void clickOnSubmitButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getSubmitButton());
        getSubmitButton().click();
    }

    public String outputText() {
        return getOutputBox().getText();
    }


}
