package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebTablesPage {

    WebDriver driver;
    WebElement addButton;
    WebElement firstNameField;
    WebElement lastNameField;
    WebElement emailField;
    WebElement ageField;
    WebElement salaryField;
    WebElement departmentField;
    WebElement submitButton;
    WebElement searchBox;
    WebElement tableBody;
    WebElement deleteRecordButton;

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddButton() {
        return driver.findElement(By.id("addNewRecordButton"));
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getAgeField() {
        return driver.findElement(By.id("age"));
    }

    public WebElement getSalaryField() {
        return driver.findElement(By.id("salary"));
    }

    public WebElement getDepartmentField() {
        return driver.findElement(By.id("department"));
    }

    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }

    public WebElement getSearchBox() {
        return driver.findElement(By.id("searchBox"));
    }

    public WebElement getTableBody() {
        return driver.findElement(By.className("rt-tbody"));
    }

    public WebElement getDeleteRecordButton() {
        return driver.findElement(By.cssSelector("span[title='Delete']"));
    }

    //-----------------------

    public void clickOnAddButton() {
        getAddButton().click();
    }

    public void inputRegistrationForm(String firstName, String lastName, String email, String age, String salary, String department) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
        getEmailField().clear();
        getEmailField().sendKeys(email);
        getAgeField().clear();
        getAgeField().sendKeys(age);
        getSalaryField().clear();
        getSalaryField().sendKeys(salary);
        getDepartmentField().clear();
        getDepartmentField().sendKeys(department);
    }

    public void clickOnSubmitButton() {
        getSubmitButton().click();
    }

    public void inputSearchBox(String text) {
        getSearchBox().clear();
        getSearchBox().sendKeys(text);
    }

    public void clickOnDeleteButton() {
        getDeleteRecordButton().click();
    }

    public String tableText() {
        return getTableBody().getText();
    }

}
