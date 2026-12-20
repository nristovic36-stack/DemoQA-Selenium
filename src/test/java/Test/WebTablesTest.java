package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class WebTablesTest extends BaseTest {

    String firstName, lastName, email, age, salary, department;
    String secondFirstName, secondLastName, secondEmail, secondAge, secondSalary, secondDepartment;

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Web Tables");
        removeAds();

        firstName = "Marko";
        lastName = "Markovic";
        email = "marko@example.com";
        age = "28";
        salary = "60000";
        department = "QA";

        secondFirstName = "Jelena";
        secondLastName = "Jovanovic";
        secondEmail = "jelena@example.com";
        secondAge = "32";
        secondSalary = "75000";
        secondDepartment = "Development";
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    public void addRecord(String firstName, String lastName, String email, String age, String salary, String department) {
        webTablesPage.clickOnAddButton();
        webTablesPage.inputRegistrationForm(firstName, lastName, email, age, salary, department);
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));
    }

    @Test(priority = 1)
    public void userCanAddOneRecord() {
        addRecord(firstName, lastName, email, age, salary, department);

        Assert.assertTrue(webTablesPage.tableText().contains(firstName));
        Assert.assertTrue(webTablesPage.tableText().contains(lastName));
        Assert.assertTrue(webTablesPage.tableText().contains(email));
        Assert.assertTrue(webTablesPage.tableText().contains(age));
        Assert.assertTrue(webTablesPage.tableText().contains(salary));
        Assert.assertTrue(webTablesPage.tableText().contains(department));
    }

    @Test(priority = 2)
    public void userCanAddMultipleRecords() {
        addRecord(firstName, lastName, email, age, salary, department);
        addRecord(secondFirstName, secondLastName, secondEmail, secondAge, secondSalary, secondDepartment);

        Assert.assertTrue(webTablesPage.tableText().contains(email));
        Assert.assertTrue(webTablesPage.tableText().contains(secondEmail));
    }

    @Test(priority = 3)
    public void userCanSearchRecordByFirstName() {
        addRecord(firstName, lastName, email, age, salary, department);
        webTablesPage.inputSearchBox(firstName);

        Assert.assertTrue(webTablesPage.tableText().contains(firstName));
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
    }

    @Test(priority = 4)
    public void userCanSearchRecordByEmail() {
        webTablesPage.inputSearchBox("alden@example.com");

        Assert.assertTrue(webTablesPage.tableText().contains("Alden"));
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
        Assert.assertFalse(webTablesPage.tableText().contains("Kierra"));
    }

    @Test(priority = 5)
    public void searchWithNonExistentDataHidesAllRecords() {
        webTablesPage.inputSearchBox("NepostojeceIme123");

        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
        Assert.assertFalse(webTablesPage.tableText().contains("Alden"));
        Assert.assertFalse(webTablesPage.tableText().contains("Kierra"));
    }

    @Test(priority = 6)
    public void userCanDeleteAddedRecord() {
        addRecord(firstName, lastName, email, age, salary, department);
        webTablesPage.inputSearchBox(email);
        Assert.assertTrue(webTablesPage.tableText().contains(email));

        webTablesPage.clickOnDeleteButton();
        Assert.assertFalse(webTablesPage.tableText().contains(email));
    }

    @Test(priority = 7)
    public void userCanDeleteAllDefaultRecords() {
        webTablesPage.clickOnDeleteButton();
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));

        webTablesPage.clickOnDeleteButton();
        Assert.assertFalse(webTablesPage.tableText().contains("Alden"));

        webTablesPage.inputSearchBox("Kierra");
        webTablesPage.clickOnDeleteButton();
        Assert.assertFalse(webTablesPage.tableText().contains("Kierra"));
    }

    @Test(priority = 8)
    public void userCannotSubmitEmptyRegistrationForm() {
        webTablesPage.clickOnAddButton();
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.getSubmitButton().isDisplayed());
    }

    @Test(priority = 9)
    public void userCannotAddRecordWithInvalidEmail() {
        webTablesPage.clickOnAddButton();
        webTablesPage.inputRegistrationForm(firstName, lastName, "marko.com", age, salary, department);
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.getSubmitButton().isDisplayed());
    }

    @Test(priority = 10)
    public void userCannotAddRecordWithNonNumericAge() {
        webTablesPage.clickOnAddButton();
        webTablesPage.inputRegistrationForm(firstName, lastName, email, "dvadeset", salary, department);
        webTablesPage.clickOnSubmitButton();

        Assert.assertTrue(webTablesPage.getSubmitButton().isDisplayed());
    }

    @Test(priority = 11)
    public void userCanDeleteSpecificUserByName() {
        webTablesPage.deleteUserByText("Alden");

        Assert.assertFalse(webTablesPage.tableText().contains("Alden"));
        Assert.assertTrue(webTablesPage.tableText().contains("Cierra"));
        Assert.assertTrue(webTablesPage.tableText().contains("Kierra"));
    }




    @Test(priority = 14)
    public void userCanEditDefaultUser() {
        webTablesPage.editUserByText("Cierra");
        webTablesPage.inputRegistrationForm("Ana", "Anic", "ana@example.com", "29", "85000", "HR");
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));

        Assert.assertTrue(webTablesPage.tableText().contains("Ana"));
        Assert.assertTrue(webTablesPage.tableText().contains("Anic"));
        Assert.assertTrue(webTablesPage.tableText().contains("ana@example.com"));
        Assert.assertFalse(webTablesPage.tableText().contains("Cierra"));
    }

    @Test(priority = 15)
    public void userCanEditNewlyAddedUser() {
        addRecord(firstName, lastName, email, age, salary, department);

        webTablesPage.inputSearchBox(email);
        webTablesPage.editUserByText(email);
        webTablesPage.inputRegistrationForm("Nikola", "Nikolic", "nikola@example.com", "35", "95000", "Management");
        webTablesPage.clickOnSubmitButton();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("submit")));

        webTablesPage.inputSearchBox("nikola@example.com");
        Assert.assertTrue(webTablesPage.tableText().contains("Nikola"));
        Assert.assertTrue(webTablesPage.tableText().contains("nikola@example.com"));
        Assert.assertFalse(webTablesPage.tableText().contains(firstName));
    }




}
