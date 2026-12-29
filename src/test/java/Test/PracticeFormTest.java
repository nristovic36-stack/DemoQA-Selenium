package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class PracticeFormTest extends BaseTest {

    String firstName, lastName, email, gender, mobile, address, state, city;

    @BeforeMethod
    public void pageSetUp() {
        // Open home page, navigate to Practice Form and initialize test data
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Forms");
        sidebarPage.clickOnMenuItem("Practice Form");
        removeAds();

        firstName = "Marko";
        lastName = "Markovic";
        email = "marko@example.com";
        gender = "Male";
        mobile = "0641234567";
        address = "Glavna 15";
        state = "NCR";
        city = "Delhi";
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void userCanSubmitFormWithAllFieldsFilled() {
        // Fill out all form fields including date of birth, subjects, hobbies and picture
        practiceFormPage.inputFirstName(firstName);
        practiceFormPage.inputLastName(lastName);
        practiceFormPage.inputEmail(email);
        practiceFormPage.clickOnGender(gender);
        practiceFormPage.inputMobileNumber(mobile);

        scrollToElement(practiceFormPage.getDateOfBirthInput());
        practiceFormPage.selectDateOfBirth("15", "May", "1995");

        practiceFormPage.inputSubject("Maths");
        practiceFormPage.inputSubject("Physics");
        practiceFormPage.clickOnHobby("Sports");
        practiceFormPage.clickOnHobby("Music");

        String filePath = new File("pom.xml").getAbsolutePath();
        practiceFormPage.uploadPicture(filePath);

        practiceFormPage.inputCurrentAddress(address);

        scrollToElement(practiceFormPage.getStateDropdown());
        practiceFormPage.selectState(state);
        practiceFormPage.selectCity(city);

        // Submit form and verify all entered data in confirmation modal
        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        wait.until(ExpectedConditions.visibilityOf(practiceFormPage.getModalTableBody()));
        Assert.assertTrue(practiceFormPage.getModalTitle().isDisplayed());
        Assert.assertEquals(practiceFormPage.getModalTitle().getText(), "Thanks for submitting the form");

        Assert.assertTrue(practiceFormPage.modalTableText().contains(firstName + " " + lastName));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(email));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(gender));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(mobile));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("15 May,1995"));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("Maths, Physics"));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("Sports, Music"));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("pom.xml"));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(address));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(state + " " + city));
    }

    @Test(priority = 2)
    public void userCanSubmitFormWithOnlyMandatoryFields() {
        // Fill only required fields, submit form and verify modal appears
        practiceFormPage.inputFirstName(firstName);
        practiceFormPage.inputLastName(lastName);
        practiceFormPage.clickOnGender(gender);
        practiceFormPage.inputMobileNumber(mobile);

        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        wait.until(ExpectedConditions.visibilityOf(practiceFormPage.getModalTableBody()));
        Assert.assertTrue(practiceFormPage.getModalTitle().isDisplayed());
        Assert.assertTrue(practiceFormPage.modalTableText().contains(firstName + " " + lastName));
    }

    @Test(priority = 3)
    public void userCannotSubmitEmptyForm() {
        // Try submitting empty form and verify confirmation modal does not open
        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        Assert.assertEquals(driver.findElements(By.id("example-modal-sizes-title-lg")).size(), 0);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 4)
    public void userCannotSubmitWithShortMobileNumber() {
        // Enter mobile number shorter than 10 digits and verify form is not submitted
        practiceFormPage.inputFirstName(firstName);
        practiceFormPage.inputLastName(lastName);
        practiceFormPage.clickOnGender(gender);
        practiceFormPage.inputMobileNumber("12345");

        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        Assert.assertEquals(driver.findElements(By.id("example-modal-sizes-title-lg")).size(), 0);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test(priority = 5)
    public void userCanSubmitFormWithFemaleGender() {
        // Submit form with Female gender selected and verify it in modal
        practiceFormPage.inputFirstName(firstName);
        practiceFormPage.inputLastName(lastName);
        practiceFormPage.clickOnGender("Female");
        practiceFormPage.inputMobileNumber(mobile);

        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        wait.until(ExpectedConditions.visibilityOf(practiceFormPage.getModalTableBody()));
        Assert.assertTrue(practiceFormPage.modalTableText().contains(firstName + " " + lastName));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("Female"));
    }

    @Test(priority = 6)
    public void userCanSubmitFormWithOtherGender() {
        // Submit form with Other gender selected and verify it in modal
        practiceFormPage.inputFirstName(firstName);
        practiceFormPage.inputLastName(lastName);
        practiceFormPage.clickOnGender("Other");
        practiceFormPage.inputMobileNumber(mobile);

        scrollToElement(practiceFormPage.getSubmitButton());
        practiceFormPage.clickOnSubmitButton();

        wait.until(ExpectedConditions.visibilityOf(practiceFormPage.getModalTableBody()));
        Assert.assertTrue(practiceFormPage.modalTableText().contains("Other"));
    }



}
