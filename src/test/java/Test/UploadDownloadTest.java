package Test;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.File;

public class UploadDownloadTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://demoqa.com");
        removeAds();
        homePage.clickOnCard("Elements");
        sidebarPage.clickOnMenuItem("Upload and Download");
        removeAds();
    }

    @Test(priority = 1)
    public void userCanClickDownloadButton() {
        Assert.assertTrue(uploadDownloadPage.getDownloadButton().isDisplayed());
        uploadDownloadPage.clickOnDownloadButton();
        Assert.assertEquals(uploadDownloadPage.getDownloadButton().getAttribute("download"), "sampleFile.jpeg");
    }

    @Test(priority = 2)
    public void userCanUploadFile() {
        String filePath = new File("pom.xml").getAbsolutePath();
        uploadDownloadPage.uploadFile(filePath);

        Assert.assertTrue(uploadDownloadPage.getUploadedFilePath().isDisplayed());
        Assert.assertTrue(uploadDownloadPage.uploadedFilePathText().contains("pom.xml"));
    }
}
