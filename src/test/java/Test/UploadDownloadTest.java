package Test;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class UploadDownloadTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        // Open home page and navigate to Upload and Download section
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homepagePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Upload and Download");
        removeAds();
    }

    @AfterMethod
    public void clearCookies() {
        driver.manage().deleteAllCookies();
    }

    @Test(priority = 1)
    public void downloadButtonIsDisplayedAndEnabled() {
        // Verify Download button is visible and clickable
        Assert.assertTrue(uploadDownloadPage.getDownloadButton().isDisplayed());
        Assert.assertTrue(uploadDownloadPage.getDownloadButton().isEnabled());
    }

    @Test(priority = 2)
    public void userCanClickDownloadButton() {
        // Click Download button and verify download file attribute
        uploadDownloadPage.clickOnDownloadButton();
        Assert.assertEquals(uploadDownloadPage.getDownloadButton().getAttribute("download"), "sampleFile.jpeg");
    }

    @Test(priority = 3)
    public void uploadedFilePathIsNotDisplayedBeforeUpload() {
        // Verify uploaded file path message is not present before uploading a file
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        Assert.assertEquals(driver.findElements(By.id("uploadedFilePath")).size(), 0);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 4)
    public void userCanUploadFile() {
        // Upload pom.xml file and verify its path is displayed on page
        String filePath = new File("pom.xml").getAbsolutePath();
        uploadDownloadPage.uploadFile(filePath);

        Assert.assertTrue(uploadDownloadPage.getUploadedFilePath().isDisplayed());
        Assert.assertTrue(uploadDownloadPage.uploadedFilePathText().contains("pom.xml"));
    }


}
