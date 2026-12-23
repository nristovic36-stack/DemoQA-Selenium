package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PracticeFormPage {

    WebDriver driver;

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
    }

    // Text input fields
    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getMobileNumberField() {
        return driver.findElement(By.id("userNumber"));
    }

    public WebElement getCurrentAddressField() {
        return driver.findElement(By.id("currentAddress"));
    }

    // Gender radio buttons
    public List<WebElement> getGenderRadioButtons() {
        return driver.findElements(By.cssSelector("#genterWrapper label"));
    }

    // Date of birth picker elements
    public WebElement getDateOfBirthInput() {
        return driver.findElement(By.id("dateOfBirthInput"));
    }

    public List<WebElement> getMonthOptions() {
        return driver.findElements(By.cssSelector(".react-datepicker__month-select option"));
    }

    public List<WebElement> getYearOptions() {
        return driver.findElements(By.cssSelector(".react-datepicker__year-select option"));
    }

    public List<WebElement> getCalendarDays() {
        return driver.findElements(By.cssSelector(".react-datepicker__day:not(.react-datepicker__day--outside-month)"));
    }

    // Subjects auto-complete elements
    public WebElement getSubjectsInput() {
        return driver.findElement(By.id("subjectsInput"));
    }

    public WebElement getSubjectOption() {
        return driver.findElement(By.cssSelector(".subjects-auto-complete__option"));
    }

    // Hobbies checkboxes
    public List<WebElement> getHobbiesCheckboxes() {
        return driver.findElements(By.cssSelector("#hobbiesWrapper label"));
    }

    // File upload input
    public WebElement getUploadPictureInput() {
        return driver.findElement(By.id("uploadPicture"));
    }

    // State and City dropdown elements
    public WebElement getStateDropdown() {
        return driver.findElement(By.id("state"));
    }

    public WebElement getStateInput() {
        return driver.findElement(By.id("react-select-3-input"));
    }

    public WebElement getCityDropdown() {
        return driver.findElement(By.id("city"));
    }

    public WebElement getCityInput() {
        return driver.findElement(By.id("react-select-4-input"));
    }

    // Submit button and confirmation modal elements
    public WebElement getSubmitButton() {
        return driver.findElement(By.id("submit"));
    }

    public WebElement getModalTitle() {
        return driver.findElement(By.id("example-modal-sizes-title-lg"));
    }

    public WebElement getModalTableBody() {
        return driver.findElement(By.cssSelector(".modal-body tbody"));
    }

    //-----------------------

    // Actions for basic text fields
    public void inputFirstName(String firstName) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }

    public void inputLastName(String lastName) {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }

    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    public void inputMobileNumber(String number) {
        getMobileNumberField().clear();
        getMobileNumberField().sendKeys(number);
    }

    public void inputCurrentAddress(String address) {
        getCurrentAddressField().clear();
        getCurrentAddressField().sendKeys(address);
    }

    // Select gender by visible label text
    public void clickOnGender(String gender) {
        for (int i = 0; i < getGenderRadioButtons().size(); i++) {
            if (getGenderRadioButtons().get(i).getText().trim().equals(gender)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", getGenderRadioButtons().get(i));
                break;
            }
        }
    }

    // Open calendar and select month, year, and day
    public void selectDateOfBirth(String day, String month, String year) {
        getDateOfBirthInput().click();

        for (int i = 0; i < getMonthOptions().size(); i++) {
            if (getMonthOptions().get(i).getText().trim().equals(month)) {
                getMonthOptions().get(i).click();
                break;
            }
        }

        for (int i = 0; i < getYearOptions().size(); i++) {
            if (getYearOptions().get(i).getText().trim().equals(year)) {
                getYearOptions().get(i).click();
                break;
            }
        }

        for (int i = 0; i < getCalendarDays().size(); i++) {
            if (getCalendarDays().get(i).getText().trim().equals(day)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", getCalendarDays().get(i));
                break;
            }
        }
    }

    // Type subject name and click autocomplete suggestion
    public void inputSubject(String subject) {
        getSubjectsInput().sendKeys(subject);
        getSubjectOption().click();
    }

    // Select hobby checkbox by visible label text
    public void clickOnHobby(String hobby) {
        for (int i = 0; i < getHobbiesCheckboxes().size(); i++) {
            if (getHobbiesCheckboxes().get(i).getText().trim().equals(hobby)) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", getHobbiesCheckboxes().get(i));
                break;
            }
        }
    }

    // Upload file using absolute file path
    public void uploadPicture(String filePath) {
        getUploadPictureInput().sendKeys(filePath);
    }

    // Select state and city from React dropdowns
    public void selectState(String stateName) {
        getStateDropdown().click();
        getStateInput().sendKeys(stateName);
        getStateInput().sendKeys(Keys.ENTER);
    }

    public void selectCity(String cityName) {
        getCityDropdown().click();
        getCityInput().sendKeys(cityName);
        getCityInput().sendKeys(Keys.ENTER);
    }

    // Submit form via JavaScript click
    public void clickOnSubmitButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", getSubmitButton());
    }

    // Return all text from confirmation modal table
    public String modalTableText() {
        return getModalTableBody().getText();
    }

}
