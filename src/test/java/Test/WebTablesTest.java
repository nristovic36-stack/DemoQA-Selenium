package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WebTablesTest extends BaseTest {

    String firstName, lastName, email, age, salary, department;

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com/webtables");
        removeAds();

        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        email = faker.internet().emailAddress();
        age = String.valueOf(faker.number().numberBetween(18, 65));
        salary = String.valueOf(faker.number().numberBetween(40000, 120000));
        department = faker.job().field();
    }

    @Test(priority = 1)
    public void userCanAddOneRecord() {
        webTablesPage.clickOnAddButton();
        webTablesPage.fillRegistrationForm(firstName, lastName, email, age, salary, department);
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));

        Assert.assertTrue(webTablesPage.tableText().contains(firstName));
        Assert.assertTrue(webTablesPage.tableText().contains(lastName));
        Assert.assertTrue(webTablesPage.tableText().contains(email));
    }

    @Test(priority = 2)
    public void userCanSearchRecordByFirstName() {
        webTablesPage.clickOnAddButton();
        webTablesPage.fillRegistrationForm(firstName, lastName, email, age, salary, department);
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));

        webTablesPage.inputSearchBox(firstName);

        Assert.assertTrue(webTablesPage.tableText().contains(firstName));
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
    }

    @Test(priority = 3)
    public void userCanEditUserRecord() {
        String updatedFirstName = faker.name().firstName();
        String updatedLastName = faker.name().lastName();
        String updatedEmail = faker.internet().emailAddress();
        String updatedAge = String.valueOf(faker.number().numberBetween(18, 65));
        String updatedSalary = String.valueOf(faker.number().numberBetween(40000, 120000));
        String updatedDepartment = faker.job().field();

        webTablesPage.editUserByText("Cierra");
        webTablesPage.fillRegistrationForm(updatedFirstName, updatedLastName, updatedEmail, updatedAge, updatedSalary, updatedDepartment);
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));

        Assert.assertTrue(webTablesPage.tableText().contains(updatedFirstName));
        Assert.assertTrue(webTablesPage.tableText().contains(updatedEmail));
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
    }

    @Test(priority = 4)
    public void userCanDeleteSpecificUserByName() {
        webTablesPage.deleteUserByText("Alden");

        Assert.assertFalse(webTablesPage.tableText().contains("Alden"));
        Assert.assertTrue(webTablesPage.tableText().contains("Cierra"));
    }

    @Test(priority = 5)
    public void userCannotSubmitEmptyRegistrationForm() {
        webTablesPage.clickOnAddButton();
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.getRegistrationFormModal().isDisplayed());
    }

    @Test(priority = 6)
    public void userCannotAddRecordWithInvalidEmail() {
        webTablesPage.clickOnAddButton();
        webTablesPage.fillRegistrationForm(firstName, lastName, "marko.com", age, salary, department);
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.getRegistrationFormModal().isDisplayed());
        Assert.assertFalse(webTablesPage.tableText().contains(firstName));
    }
}
