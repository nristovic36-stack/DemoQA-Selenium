package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UploadDownloadPage {

    WebDriver driver;

    public UploadDownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page elements
    public WebElement getDownloadButton() {
        return driver.findElement(By.id("downloadButton"));
    }

    public WebElement getUploadFileInput() {
        return driver.findElement(By.id("uploadFile"));
    }

    public WebElement getUploadedFilePath() {
        return driver.findElement(By.id("uploadedFilePath"));
    }

    //-----------------------

    // Click on Download button
    public void clickOnDownloadButton() {
        getDownloadButton().click();
    }

    // Upload file using file path
    public void uploadFile(String filePath) {
        getUploadFileInput().sendKeys(filePath);
    }

    // Get uploaded file path text
    public String uploadedFilePathText() {
        return getUploadedFilePath().getText();
    }










}
