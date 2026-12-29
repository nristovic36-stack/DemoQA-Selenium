package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebTablesPage {

    WebDriver driver;

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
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
        return driver.findElement(By.tagName("tbody"));
    }

    public WebElement getDeleteRecordButton() {
        return driver.findElement(By.cssSelector("span[title='Delete']"));
    }

    public List<WebElement> getRows() {
        return driver.findElements(By.cssSelector("tbody tr"));
    }

    //-----------------------

    // Click on Add button to open registration form
    public void clickOnAddButton() {
        getAddButton().click();
    }

    // Fill out all fields in registration form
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

    // Click on Submit button
    public void clickOnSubmitButton() {
        getSubmitButton().click();
    }

    // Type text into search box
    public void inputSearchBox(String text) {
        getSearchBox().click();
        getSearchBox().clear();
        getSearchBox().sendKeys(text);
    }

    // Click on the first visible Delete icon
    public void clickOnDeleteButton() {
        getDeleteRecordButton().click();
    }

    // Find row by user text and click Edit icon
    public void editUserByText(String userText) {
        for (int i = 0; i < getRows().size(); i++) {
            if (getRows().get(i).getText().contains(userText)) {
                WebElement editBtn = getRows().get(i).findElement(By.cssSelector("span[title='Edit']"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", editBtn);
                editBtn.click();
                break;
            }
        }
    }

    // Find row by user text and click Delete icon
    public void deleteUserByText(String userText) {
        for (int i = 0; i < getRows().size(); i++) {
            if (getRows().get(i).getText().contains(userText)) {
                WebElement deleteBtn = getRows().get(i).findElement(By.cssSelector("span[title='Delete']"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", deleteBtn);
                deleteBtn.click();
                break;
            }
        }
    }

    // Get all text from the table body
    public String tableText() {
        return getTableBody().getText();
    }




}
