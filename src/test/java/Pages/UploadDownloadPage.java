package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UploadDownloadPage {

    WebDriver driver;
    WebElement downloadButton;
    WebElement uploadInput;
    WebElement uploadedFilePath;

    public UploadDownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getDownloadButton() {
        return driver.findElement(By.id("downloadButton"));
    }

    public WebElement getUploadInput() {
        return driver.findElement(By.id("uploadFile"));
    }

    public WebElement getUploadedFilePath() {
        return driver.findElement(By.id("uploadedFilePath"));
    }

    //-----------------------

    public void clickOnDownloadButton() {
        getDownloadButton().click();
    }

    public void uploadFile(String filePath) {
        getUploadInput().sendKeys(filePath);
    }

    public String uploadedFilePathText() {
        return getUploadedFilePath().getText();
    }

}
