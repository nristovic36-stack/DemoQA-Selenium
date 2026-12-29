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

    // Page elements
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

    public List<WebElement> getGenderRadioButtons() {
        return driver.findElements(By.cssSelector("#genterWrapper label"));
    }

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

    public WebElement getSubjectsInput() {
        return driver.findElement(By.id("subjectsInput"));
    }

    public WebElement getSubjectOption() {
        return driver.findElement(By.cssSelector(".subjects-auto-complete__option"));
    }

    public List<WebElement> getHobbiesCheckboxes() {
        return driver.findElements(By.cssSelector("#hobbiesWrapper label"));
    }

    public WebElement getUploadPictureInput() {
        return driver.findElement(By.id("uploadPicture"));
    }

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

    // Input first name
    public void inputFirstName(String firstName) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }

    // Input last name
    public void inputLastName(String lastName) {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }

    // Input email address
    public void inputEmail(String email) {
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    // Input mobile number
    public void inputMobileNumber(String number) {
        getMobileNumberField().clear();
        getMobileNumberField().sendKeys(number);
    }

    // Input current address
    public void inputCurrentAddress(String address) {
        getCurrentAddressField().clear();
        getCurrentAddressField().sendKeys(address);
    }

    // Select gender radio button by name
    public void clickOnGender(String gender) {
        for (int i = 0; i < getGenderRadioButtons().size(); i++) {
            if (getGenderRadioButtons().get(i).getText().trim().equals(gender)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getGenderRadioButtons().get(i));
                getGenderRadioButtons().get(i).click();
                break;
            }
        }
    }

    // Open calendar and select month, year and day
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
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getCalendarDays().get(i));
                getCalendarDays().get(i).click();
                break;
            }
        }
    }


    // Type subject and select from dropdown
    public void inputSubject(String subject) {
        getSubjectsInput().sendKeys(subject);
        getSubjectOption().click();
    }


    // Select hobby checkbox by name
    public void clickOnHobby(String hobby) {
        for (int i = 0; i < getHobbiesCheckboxes().size(); i++) {
            if (getHobbiesCheckboxes().get(i).getText().trim().equals(hobby)) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getHobbiesCheckboxes().get(i));
                getHobbiesCheckboxes().get(i).click();
                break;
            }
        }
    }


    // Upload picture from path
    public void uploadPicture(String filePath) {
        getUploadPictureInput().sendKeys(filePath);
    }

    // Select state from dropdown
    public void selectState(String stateName) {
        getStateDropdown().click();
        getStateInput().sendKeys(stateName);
        getStateInput().sendKeys(Keys.ENTER);
    }

    // Select city from dropdown
    public void selectCity(String cityName) {
        getCityDropdown().click();
        getCityInput().sendKeys(cityName);
        getCityInput().sendKeys(Keys.ENTER);
    }

    // Scroll to submit button and click it
    public void clickOnSubmitButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", getSubmitButton());
        getSubmitButton().click();
    }

    // Get text from confirmation modal table
    public String modalTableText() {
        return getModalTableBody().getText();
    }




}
